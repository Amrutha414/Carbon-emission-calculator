package com.carbon.app.controller;

import com.carbon.app.model.User;
import com.carbon.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // =========================
    // SIGNUP (JSON)
    // =========================
    @PostMapping("/signup")
    public Map<String, String> signup(@RequestBody Map<String, String> body) {

        String username = body.get("username");
        String email = body.get("email");
        String password = body.get("password");

        User existing = userRepository.findByUsername(username);
        if (existing != null) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password);
        user.setCoins(0);

        userRepository.save(user);

        Map<String, String> res = new HashMap<>();
        res.put("message", "Signup successful!");

        return res;
    }

    // =========================
    // LOGIN (JSON)
    // =========================
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body) {

        String username = body.get("username");
        String password = body.get("password");

        User user = userRepository.findByUsername(username);

        if (user == null || !user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid credentials");
        }

        Map<String, Object> res = new HashMap<>();
        res.put("access_token", "dummy-token");
        res.put("username", user.getUsername());

        return res;
    }
}