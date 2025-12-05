package com.houserental.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class HealthController {
    
    @GetMapping("/health")
    public ResponseEntity<?> healthCheck() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("message", "House Rental Backend is running!");
        health.put("timestamp", LocalDateTime.now());
        health.put("service", "House Rental Platform");
        health.put("version", "1.0.0");
        return ResponseEntity.ok(health);
    }
    
    @GetMapping("/")
    public ResponseEntity<?> welcome() {
        Map<String, String> welcome = new HashMap<>();
        welcome.put("message", "Welcome to House Rental Platform API");
        welcome.put("version", "1.0.0");
        welcome.put("health", "/api/health");
        welcome.put("documentation", "Use /api/health to check server status");
        return ResponseEntity.ok(welcome);
    }
}