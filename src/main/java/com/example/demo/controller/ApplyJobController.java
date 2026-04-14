package com.example.demo.controller;

import java.util.List;
import java.util.Optional;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.ApplayJob;
import com.example.demo.repository.ApplyJobRepo;

@RestController
@RequestMapping("/api/apply")
@CrossOrigin("*")
public class ApplyJobController {
	
	@Autowired
	private ApplyJobRepo repo;
	
	@GetMapping("/job/{jobId}")
	@ResponseBody
	public List<ApplyJobRepo> getApplicants(@PathVariable int jobId) {
	    return repo.findByJobId(jobId);
	}
	
	
	@PostMapping("/add")
	public String applyJob(@RequestBody ApplayJob applayJob) {

	    Optional<ApplayJob> existing =
	        repo.findByJobIdAndUserEmail(applayJob.getJobId(), applayJob.getUserEmail());

	    if (existing.isPresent()) {
	        return "Already Applied!";
	    } else {
	        repo.save(applayJob);
	        return "Applied Successfully!";
	    }
	}
}
