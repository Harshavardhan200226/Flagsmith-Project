package com.normal.service;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Reads feature flags from the Flagsmith REST API (no extra library needed).
 * Results are cached for 10 seconds. If Flagsmith is unreachable or the key is
 * missing, safe defaults are used so the shop never crashes.
 */
@Service
public class FlagService {

    private static final String URL = "https://edge.api.flagsmith.com/api/v1/flags/";
    private static final long CACHE_MS = 10_000;

    private final RestClient http = RestClient.create();
    private final String key = System.getenv("FLAGSMITH_SERVER_SIDE_ENVIRONMENT_KEY");

    private volatile Map<String, Object> cache = defaults();
    private volatile long fetchedAt = 0;

    private static Map<String, Object> defaults() {
        Map<String, Object> m = new HashMap<>();
        m.put("show_demo_button", false);
        m.put("free_shipping_banner", false);
        m.put("banner_text", "");
        m.put("discount_percent", 0);
        return m;
    }

    public Map<String, Object> get() {
        if (System.currentTimeMillis() - fetchedAt > CACHE_MS) refresh();
        return cache;
    }

    /** Discount (0-90) that checkout applies. 0 when the flag is off. */
    public double discountPercent() {
        Object v = get().get("discount_percent");
        return v instanceof Number n ? n.doubleValue() : 0;
    }

    @SuppressWarnings("unchecked")
    private synchronized void refresh() {
        fetchedAt = System.currentTimeMillis();   // also prevents hammering the API when it fails
        if (key == null || key.isBlank()) {
            System.out.println("FLAGSMITH_SERVER_SIDE_ENVIRONMENT_KEY is not set, using default flags.");
            return;
        }
        try {
            List<Map<String, Object>> list = http.get()
                .uri(URL)
                .header("X-Environment-Key", key)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {});
            if (list == null) return;

            Map<String, Object> out = defaults();
            for (Map<String, Object> f : list) {
                String name = String.valueOf(((Map<String, Object>) f.get("feature")).get("name"));
                boolean enabled = Boolean.TRUE.equals(f.get("enabled"));
                Object value = f.get("feature_state_value");

                switch (name) {
                    case "show_demo_button" -> out.put("show_demo_button", enabled);
                    case "free_shipping_banner" -> {
                        out.put("free_shipping_banner", enabled);
                        if (value != null && !String.valueOf(value).isBlank())
                            out.put("banner_text", String.valueOf(value));
                    }
                    case "discount_percent" -> {
                        double pct = 0;
                        try { pct = Double.parseDouble(String.valueOf(value)); } catch (Exception ignored) {}
                        out.put("discount_percent", enabled ? Math.max(0, Math.min(90, pct)) : 0);
                    }
                    default -> { }
                }
            }
            cache = out;
        } catch (Exception e) {
            System.out.println("Flagsmith unavailable, keeping previous flags: " + e.getMessage());
        }
    }
}