package com.append.expense_tracker.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/")
    public String showLoginPage(){
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashBoard(){
        return "dashboard";
    }

    @GetMapping("/user-register-page")
    public String userRegistrationPage(){
        return "user-register";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Clear all session data
        return "login"; // Redirect to login page
    }
}
