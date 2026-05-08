package com.collegehire.placementportal.controller;

import com.collegehire.placementportal.entity.Job;
import com.collegehire.placementportal.service.JobService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Indicates that this class is a REST controller and will handle HTTP requests
@RequestMapping("/jobs") // Base URL for all job-related endpoints
@CrossOrigin("*") // Allow requests from any origin (for development purposes)
public class JobController {

    @Autowired
    private JobService service;

    @PostMapping
    public Job createJob(
            @Valid
            @RequestBody Job job
    ) {

        return service.createJob(job);
    }

    @GetMapping
    public List<Job> getAllJobs() {

        return service.getAllJobs();
    }

    @DeleteMapping("/{id}")
    public void deleteJob(
            @PathVariable Long id
    ) {

        service.deleteJob(id);
    }
}