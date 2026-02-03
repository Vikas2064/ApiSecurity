package com.security.api.demo.controller;

import com.security.api.demo.dto.UserRegistrationRequest;
import com.security.api.demo.services.UserRegistrationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRegistrationService registrationService;

    public UserController(UserRegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    // PUBLIC
    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody UserRegistrationRequest request) {

        registrationService.register(request);
        return ResponseEntity.ok("User registered successfully");
    }

//    @PostMapping("/login")
//    public String login() {
//        return "Login endpoint";
//    }
}

