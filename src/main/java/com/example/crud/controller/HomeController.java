package com.example.crud.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Java CRUD API에 오신 것을 환영합니다!");
        response.put("version", "1.0.0");
        response.put("endpoints", Map.of(
            "users", "/api/users",
            "swagger", "/swagger-ui.html",
            "api-docs", "/api-docs",
            "h2-console", "/h2-console"
        ));
        return ResponseEntity.ok(response);
    }
}
