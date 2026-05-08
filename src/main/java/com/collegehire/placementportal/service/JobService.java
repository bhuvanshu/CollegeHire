package com.collegehire.placementportal.service;

import com.collegehire.placementportal.entity.Job;
import com.collegehire.placementportal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Indicates that this class is a service component in the Spring context
public class JobService {

    @Autowired
    private JobRepository repository;

    public Job createJob(Job job) {

        return repository.save(job);
    }

    public List<Job> getAllJobs() {

        return repository.findAll();
    }

    public void deleteJob(Long id) {

        repository.deleteById(id);
    }
}