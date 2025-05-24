package com.cct.csd.gardastationmanager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // This tells Spring that this class is a controller (handles web requests)
public class AuthController {

    // When user goes to /login, it returns the login view
    @GetMapping("/login")
    public String showLoginPage() {
        return "auth/login"; // This points to templates/auth/login.html
    }
}