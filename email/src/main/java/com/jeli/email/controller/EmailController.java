package com.jeli.email.controller;

import com.jeli.email.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public String sendEmail(@RequestBody Map<String, String> request) {
        emailService.sendMessage(request.get("to"), request.get("subject"), request.get("body"));
        return "Email terkirim";
    }
}
