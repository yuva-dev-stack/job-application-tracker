package com.jobtracker.job_tracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobtracker.job_tracker.entity.JobApplication;
import com.jobtracker.job_tracker.repository.JobApplicationRepository;

@RestController
@RequestMapping("/applications")
public class JobApplicationController {

    private final JobApplicationRepository repository;

    public JobApplicationController(JobApplicationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<JobApplication> getAllApplications() {
        return repository.findAll();
    }

    @PostMapping
    public JobApplication addApplication(
            @RequestBody JobApplication jobApplication) {
        return repository.save(jobApplication);
    }

    @PutMapping("/{id}")
    public JobApplication updateApplication(
            @PathVariable Long id,
            @RequestBody JobApplication updatedApplication) {

        JobApplication application = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        application.setCompanyName(updatedApplication.getCompanyName());
        application.setJobRole(updatedApplication.getJobRole());
        application.setLocation(updatedApplication.getLocation());
        application.setStatus(updatedApplication.getStatus());
        application.setAppliedDate(updatedApplication.getAppliedDate());

        return repository.save(application);
    }

    @DeleteMapping("/{id}")
    public String deleteApplication(@PathVariable Long id) {
        repository.deleteById(id);
        return "Application deleted successfully";
    }
}