package com.example.Xpend.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/public")
    public ResponseEntity<String> publicEndpoint() {
        return ResponseEntity.ok("public ok");
    }

    @GetMapping("/private")
    public ResponseEntity<String> privateEndpoint(@AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok("private ok - user: " + (user != null ? user.getUsername() : "anonymous"));
    }
}

