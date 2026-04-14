package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Job;
import com.example.demo.repository.JobRepo;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobRepo jobRepo;

    // ADD JOB
    @PostMapping("/add")
    public Job addJob(@RequestBody Job job) {
        return jobRepo.save(job);
    }

    // GET ALL JOBS
    @GetMapping("/all")
    public List<Job> getAllJobs() {
        return jobRepo.findAll();
    }
}

