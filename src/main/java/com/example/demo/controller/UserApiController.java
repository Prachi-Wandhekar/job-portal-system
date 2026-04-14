package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.User;
import com.example.demo.services.UserServices;

import jakarta.servlet.http.HttpSession;

@RestController   // 🔥 IMPORTANT
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserApiController {

    @Autowired
    private UserServices service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.saveUser(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user, HttpSession session) {

        User u = service.login(user.getEmail(), user.getPassword());

        if (u != null) {
            session.setAttribute("email", u.getEmail());
            session.setAttribute("role", u.getRole());

            if (u.getRole().equals("RECRUITER")) {
                return "/recruiter/dashboard";
            } else {
                return "/user/dashboard";
            }
        } else {
            return "invalid";
        }
    }
}