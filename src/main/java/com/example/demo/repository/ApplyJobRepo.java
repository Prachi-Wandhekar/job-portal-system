package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.ApplayJob;

public interface ApplyJobRepo extends JpaRepository<ApplayJob, Integer> {

	Optional<ApplayJob> findByJobIdAndUserEmail(int jobId, String userEmail);

	List<ApplyJobRepo> findByJobId(int jobId);

}