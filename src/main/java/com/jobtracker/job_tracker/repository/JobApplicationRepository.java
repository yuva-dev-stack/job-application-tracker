package com.jobtracker.job_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobtracker.job_tracker.entity.JobApplication;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {
}