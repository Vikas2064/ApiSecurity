package com.security.api.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ResourceController {

    // Accessible by any authenticated user
    @GetMapping("/profile")
    public String profile(Authentication authentication) {
        return "Hello " + authentication.getName();
    }

    // Accessible ONLY by ADMIN
    @GetMapping("/admin")
    public String admin() {
        return "Admin-only resource";
    }
}

