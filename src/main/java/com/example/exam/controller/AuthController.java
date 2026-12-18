package com.example.exam.controller;

import com.example.exam.model.AppUser;
import com.example.exam.repository.UserRepository;
import jakarta.validation.constraints.Size;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    public AuthController(UserRepository users, PasswordEncoder encoder) {
        this.users=users; this.encoder=encoder;
    }
    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/register")
    public String register() { return "register"; }

    @PostMapping("/register")
    public String createAccount(@RequestParam String username,
                                @RequestParam @Size(min=6, message="Password must have at least 6 characters") String password,
                                Model model) {
        username = username.trim();
        if (username.isBlank() || username.length() > 80) {
            model.addAttribute("error", "Username must be between 1 and 80 characters.");
            return "register";
        }
        if (password.length() < 6) {
            model.addAttribute("error", "Password must have at least 6 characters.");
            return "register";
        }
        if (users.existsByUsername(username)) {
            model.addAttribute("error", "That username is already registered.");
            return "register";
        }
        users.save(new AppUser(username, encoder.encode(password)));
        return "redirect:/login?registered";
    }
}
