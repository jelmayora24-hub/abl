package com.jeli.auth.controller;

import com.jeli.auth.dto.AuthResponse;
import com.jeli.auth.dto.LoginRequest;
import com.jeli.auth.dto.RegisterRequest;
import com.jeli.auth.model.User;
import com.jeli.auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
