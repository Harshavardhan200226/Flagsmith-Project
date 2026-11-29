package com.normal.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.normal.entity.OrderItem;
import com.normal.entity.Product;
import com.normal.entity.ShopOrder;
import com.normal.entity.User;
import com.normal.exception.ApiException;
import com.normal.repository.OrderRepository;
import com.normal.repository.ProductRepository;
import com.normal.repository.UserRepository;
import com.normal.service.FlagService;

@RestController
@RequestMapping("/api")
public class ShopController {

    private record Session(long userId, String name) {}

    private final ProductRepository products;
    private final UserRepository users;
    private final OrderRepository orders;
    private final FlagService flags;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    // Login tokens are kept in memory: users log in again after a server restart
    private final Map<String, Session> sessions = new ConcurrentHashMap<>();

    public ShopController(ProductRepository products, UserRepository users, OrderRepository orders,
                          FlagService flags) {
        this.products = products;
        this.users = users;
        this.orders = orders;
        this.flags = flags;
    }

    private Map<String, Object> startSession(User u) {
        String token = UUID.randomUUID().toString().replace("-", "");
        sessions.put(token, new Session(u.id, u.name));
        return Map.of("token", token, "name", u.name);
    }

    private Session requireUser(String header) {
        Session s = header == null ? null : sessions.get(header.replace("Bearer ", ""));
        if (s == null) throw new ApiException(HttpStatus.UNAUTHORIZED, "Please log in to continue.");
        return s;
    }

    // ---------- Auth ----------
    @PostMapping("/auth/register")
    public Map<String, Object> register(@RequestBody Map<String, String> b) {
        String name = b.getOrDefault("name", "").trim();
        String email = b.getOrDefault("email", "").trim().toLowerCase();
        String password = b.getOrDefault("password", "");
        if (name.isEmpty() || email.isEmpty() || password.length() < 6)
            throw new ApiException(HttpStatus.BAD_REQUEST, "Enter a name, email and a password of 6+ characters.");
        if (users.existsByEmail(email))
            throw new ApiException(HttpStatus.CONFLICT, "That email is already registered.");
        User u = new User();
        u.name = name;
        u.email = email;
        u.password = encoder.encode(password);
        return startSession(users.save(u));
    }

    @PostMapping("/auth/login")
    public Map<String, Object> login(@RequestBody Map<String, String> b) {
        User u = users.findByEmail(b.getOrDefault("email", "").trim().toLowerCase()).orElse(null);
        if (u == null || !encoder.matches(b.getOrDefault("password", ""), u.password))
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Email or password is incorrect.");
        return startSession(u);
    }

    // ---------- Products ----------
    @GetMapping("/products")
    public List<Product> list(@RequestParam(required = false) String category,
                              @RequestParam(required = false) String q) {
        String cat = (category == null || category.equals("All")) ? "" : category;
        return products.search(cat, q == null ? "" : q.trim());
    }

    @GetMapping("/products/{id}")
    public Product one(@PathVariable Long id) {
        return products.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Product not found."));
    }

    // ---------- Orders ----------
    // Prices and stock are always checked on the server, never trusted from the browser.
    @SuppressWarnings("unchecked")
    @Transactional
    @PostMapping("/orders")
    public Map<String, Object> placeOrder(@RequestHeader(value = "Authorization", required = false) String auth,
                                          @RequestBody Map<String, Object> body) {
        Session s = requireUser(auth);
        List<Map<String, Object>> items = (List<Map<String, Object>>) body.get("items");
        String address = String.valueOf(body.getOrDefault("address", "")).trim();
        if (items == null || items.isEmpty() || address.isEmpty())
            throw new ApiException(HttpStatus.BAD_REQUEST, "Add items and a delivery address.");

        ShopOrder order = new ShopOrder();
        order.userId = s.userId();
        order.address = address;
        double total = 0;

        for (Map<String, Object> i : items) {
            Long pid = ((Number) i.get("id")).longValue();
            int qty = ((Number) i.get("qty")).intValue();
            Product p = products.findById(pid)
                .orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "Invalid item in your cart."));
            if (qty < 1) throw new ApiException(HttpStatus.BAD_REQUEST, "Invalid item in your cart.");
            if (products.reduceStock(pid, qty) == 0)
                throw new ApiException(HttpStatus.BAD_REQUEST, "Not enough stock for " + p.name + ".");

            OrderItem oi = new OrderItem();
            oi.productId = pid;
            oi.name = p.name;
            oi.size = String.valueOf(i.getOrDefault("size", ""));
            oi.qty = qty;
            oi.price = p.price;
            order.items.add(oi);
            total += p.price * qty;
        }
        // Feature flag "discount_percent": the server applies it, never the browser
        total = total * (1 - flags.discountPercent() / 100.0);
        order.total = Math.round(total * 100) / 100.0;
        orders.save(order);
        return Map.of("id", order.id, "total", order.total);
    }

    @GetMapping("/orders")
    public List<ShopOrder> myOrders(@RequestHeader(value = "Authorization", required = false) String auth) {
        return orders.findByUserIdOrderByIdDesc(requireUser(auth).userId());
    }
 // GET /api/flags -> show_demo_button, free_shipping_banner, banner_text, discount_percent
    @GetMapping("/flags")
    public Map<String, Object> featureFlags() {
        return flags.get();
    }
}