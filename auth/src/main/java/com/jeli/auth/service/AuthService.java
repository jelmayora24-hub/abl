package com.jeli.auth.service;

import com.jeli.auth.dto.AuthResponse;
import com.jeli.auth.dto.LoginRequest;
import com.jeli.auth.dto.RegisterRequest;
import com.jeli.auth.model.User;
import com.jeli.auth.repository.UserRepository;
import com.jeli.auth.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public User register(RegisterRequest request) {
        User user = userRepository.findByUsername(request.getUsername());
        if (user == null) {
            user = new User();
        }
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setToken(jwtUtil.generateToken(request.getUsername()));
        return userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername());
        String token = jwtUtil.generateToken(user.getUsername());
        user.setToken(token);
        userRepository.save(user);

        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setUsername(user.getUsername());
        response.setRole(user.getRole());
        return response;
    }
}
