package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Job;
import com.example.demo.repository.JobRepo;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/jobs")
public class RecruiterController {

    @Autowired
    private JobRepo repo;

    // open form page
    @GetMapping("/recruiter/dashboard")
    public String recruiterDashboard() {
        return "recruiter-dashboard";
    }
    
    @PostMapping("/save")
    public String saveJob(Job job, HttpSession session) {

        String role = (String) session.getAttribute("role");

        if(!"RECRUITER".equals(role)) {
            return "redirect:/login";
        }

        repo.save(job);
        return "redirect:/jobs/dashboard";
    }
}
