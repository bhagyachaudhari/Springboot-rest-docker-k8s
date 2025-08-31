package com.example.springbootrestdockerk8s.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.time.Instant;
import java.util.Map;


@RestController
@RequestMapping("/api")
public class HelloController {


    @GetMapping("/hello")
    public ResponseEntity<Map<String, Object>> hello() {
        return ResponseEntity.ok(Map.of(
                "message", "Hello from Spring Boot!",
                "timestamp", Instant.now().toString()
        ));
    }


    @GetMapping("/hello/{name}")
    public ResponseEntity<Map<String, Object>> helloName(@PathVariable String name) {
        return ResponseEntity.ok(Map.of(
                "message", String.format("Hello, %s!", name),
                "timestamp", Instant.now().toString()
        ));
    }
}