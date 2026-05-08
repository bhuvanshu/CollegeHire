package com.collegehire.placementportal.repository;

import com.collegehire.placementportal.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository
        extends JpaRepository<Job, Long> {

}