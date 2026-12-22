package com.carbon.app.service;

import com.carbon.app.model.User;
import com.carbon.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    public String signup(String username, String email, String password) {

        if (repo.findByUsername(username) != null) {
            return "Username already exists";
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password);

        repo.save(user);

        return "Signup successful";
    }

    public String login(String username, String password) {

        User user = repo.findByUsername(username);

        if (user == null || !user.getPassword().equals(password)) {
            return "Invalid username or password";
        }

        return "Login successful";
    }
}