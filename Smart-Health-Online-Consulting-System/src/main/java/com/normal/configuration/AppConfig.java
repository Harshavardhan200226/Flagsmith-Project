package com.normal.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.nio.charset.StandardCharsets;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.security.MessageDigest;
import java.util.HexFormat;

@Configuration
public class AppConfig {

    public interface SimplePasswordEncoder {
        String encode(String rawPassword);
        boolean matches(String rawPassword, String encodedPassword);
    }

    @Bean
    public SimplePasswordEncoder passwordEncoder() {
        return new SimplePasswordEncoder() {
            @Override
            public String encode(String rawPassword) {
                try {
                    MessageDigest digest = MessageDigest.getInstance("SHA-256");
                    byte[] hash = digest.digest(rawPassword.getBytes(StandardCharsets.UTF_8));
                    return HexFormat.of().formatHex(hash);
                } catch (Exception e) {
                    throw new RuntimeException("Error hashing password", e);
                }
            }

            @Override
            public boolean matches(String rawPassword, String encodedPassword) {
                return encode(rawPassword).equals(encodedPassword);
            }
        };
    }
}