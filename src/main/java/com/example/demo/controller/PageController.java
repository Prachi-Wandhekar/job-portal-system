package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller   // 🔥 IMPORTANT
public class PageController {
	
	@GetMapping("/register")
	public String registerPage() {
	    return "register"; // register.jsp
	}
	
	@GetMapping("/login")
	public String loginPage() {
	    return "login"; // login.jsp
	}

    @GetMapping("/user/dashboard")
    public String userDashboard() {
        return "dashboard";
    }

    @GetMapping("/recruiter/dashboard")
    public String recruiterDashboard() {
        return "recruiterDashboard";
    }

    @GetMapping("/")
    public String home() {
        return "login"; // login.jsp
    }
}