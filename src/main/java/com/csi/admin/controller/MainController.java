package com.csi.admin.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class MainController {

    @GetMapping("/api/status")
    public Map<String, String> status() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "ACTIVE");
        response.put("system", "CSI Church Administration Platform");
        response.put("version", "1.0.0");
        return response;
    }

    @GetMapping("/api")
    public Map<String, Object> apiInfo() {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "CSI REST API is functional");

        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("auth", "/api/auth/**");
        endpoints.put("locations", "/api/locations/**");
        endpoints.put("dashboard", "/api/dashboard/**");
        endpoints.put("emergency", "/api/emergency/**");

        response.put("endpoints", endpoints);
        return response;
    }
}
