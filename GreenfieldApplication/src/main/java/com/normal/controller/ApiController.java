package com.normal.controller;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.normal.entity.VisitRequest;
import com.normal.repository.VisitRequestRepository;
import com.normal.service.TriageService;

@RestController
@RequestMapping("/api")
public class ApiController {

    record TriageBody(String reason, @JsonProperty("red_flag") boolean redFlag) {}
    record ContactBody(String name, String phone, String message) {}
    record StatusBody(String status) {}

    private static final Map<String, Integer> ORDER = Map.of(
            "Emergency", 0, "Same day", 1, "Within 48 hours", 2, "Call the clinic", 3, "Routine", 4);
    private static final Set<String> STATUSES = Set.of("new", "contacted", "booked", "closed");

    private final TriageService triage;
    private final VisitRequestRepository repo;

    public ApiController(TriageService triage, VisitRequestRepository repo) {
        this.triage = triage;
        this.repo = repo;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }

    @PostMapping("/triage")
    public ResponseEntity<?> triage(@RequestBody TriageBody body) {
        String reason = body.reason() == null ? "" : body.reason().trim();
        if (reason.isEmpty() && !body.redFlag()) {
            return error(HttpStatus.BAD_REQUEST, "Describe the reason for the visit first");
        }
        TriageService.Result r = triage.triage(reason, body.redFlag());
        return ResponseEntity.ok(Map.of("urgency", r.urgency(), "advice", r.advice(),
                "disclaimer", "Estimate only. Not medical advice."));
    }

    @PostMapping("/requests")
    public ResponseEntity<?> create(@RequestBody ContactBody body) {
        String name = clean(body.name(), 80).replaceAll("[<>&]", "");
        String phone = clean(body.phone(), 20);
        String message = clean(body.message(), 500);
        if (name.isEmpty() || message.isEmpty()) {
            return error(HttpStatus.BAD_REQUEST, "name and message are required");
        }
        if (!phone.matches("[+()\\d\\s-]{7,20}")) {
            return error(HttpStatus.BAD_REQUEST, "Enter a valid phone number");
        }
        TriageService.Result r = triage.triage(message, false);
        if (r.urgency().equals("Emergency")) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(Map.of(
                    "error", "This sounds like an emergency. Call your local emergency number now.",
                    "urgency", r.urgency(), "advice", r.advice()));
        }
        VisitRequest v = new VisitRequest();
        v.name = name;
        v.phone = phone;
        v.message = message;
        v.urgency = r.urgency();
        v.created = LocalDateTime.now().withNano(0).toString();
        repo.save(v);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                Map.of("id", v.id, "urgency", r.urgency(), "advice", r.advice()));
    }

    @GetMapping("/staff/requests")
    public List<VisitRequest> list() {
        List<VisitRequest> all = new ArrayList<>(repo.findAll());
        all.sort(Comparator.<VisitRequest>comparingInt(v -> ORDER.getOrDefault(v.urgency, 9))
                .thenComparing(v -> v.created == null ? "" : v.created));
        return all;
    }

    @PatchMapping("/staff/requests/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody StatusBody body) {
        if (body.status() == null || !STATUSES.contains(body.status())) {
            return error(HttpStatus.BAD_REQUEST, "status must be new, contacted, booked or closed");
        }
        return repo.findById(id).<ResponseEntity<?>>map(v -> {
            v.status = body.status();
            repo.save(v);
            return ResponseEntity.ok(Map.of("id", id, "status", v.status));
        }).orElseGet(() -> error(HttpStatus.NOT_FOUND, "not found"));
    }

    private static String clean(String s, int max) {
        String t = s == null ? "" : s.trim();
        return t.length() > max ? t.substring(0, max) : t;
    }

    private static ResponseEntity<Map<String, String>> error(HttpStatus status, String msg) {
        return ResponseEntity.status(status).body(Map.of("error", msg));
    }
}