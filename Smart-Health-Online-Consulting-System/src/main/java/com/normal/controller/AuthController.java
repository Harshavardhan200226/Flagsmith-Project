package com.normal.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.normal.configuration.AppConfig.SimplePasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.normal.entity.Role;
import com.normal.entity.User;
import com.normal.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired private UserRepository userRepo;
    @Autowired private SimplePasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userRepo.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already registered.");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return ResponseEntity.ok(userRepo.save(user));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> req) {
        Optional<User> opt = userRepo.findByEmail(req.get("email"));
        if (opt.isPresent() && passwordEncoder.matches(req.get("password"), opt.get().getPassword())) {
            User u = opt.get();
            return ResponseEntity.ok(Map.of(
                "userId", u.getId(),
                "name", u.getFullName(),
                "role", u.getRole().name()
            ));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
    }

    @GetMapping("/doctors")
    public List<User> getAllDoctors() {
        return userRepo.findByRoleNot(Role.PATIENT);
    }

    @GetMapping("/seniors")
    public List<User> getSeniorConsultants() {
        return userRepo.findByRole(Role.SENIOR_CONSULTANT);
    }
}
