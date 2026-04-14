//package com.example.demo.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.*;
//
//import com.example.demo.model.User;
//import com.example.demo.services.UserServices;
//
//import jakarta.servlet.http.HttpSession;
//
//@Controller
//@CrossOrigin("*")
//@RequestMapping("/api/users")
//public class UserController {
//
//    @Autowired
//    private UserServices service;
//
//    @GetMapping("/all")
//    public List<User> getUsers() {
//        return service.getAllUsers();
//    }
//
//    @PostMapping("/register")
//    public User register(@RequestBody User user) {
//        return service.saveUser(user);
//    }
//
//    @PostMapping("/login")
//    public String login(@RequestBody User user, HttpSession session) {
//
//        User u = service.login(user.getEmail(), user.getPassword());
//
//        if (u != null) {
//
//            session.setAttribute("email", u.getEmail());
//            session.setAttribute("role", u.getRole());
//
//            // 🔥 ROLE BASED REDIRECT
//            if (u.getRole().equals("RECRUITER")) {
//                return "/recruiter/dashboard";
//            } else {
//                return "/user/dashboard";
//            }
//
//        } else {
//            return "invalid";
//        }
//    }
//    @GetMapping("/user/dashboard")
//    public String userDashboard() {
//        return "dashboard"; // dashboard.jsp
//    }
//    
//}