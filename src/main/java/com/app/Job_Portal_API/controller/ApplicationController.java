package com.app.Job_Portal_API.controller;

import com.app.Job_Portal_API.dto.JobRequest;
import com.app.Job_Portal_API.entity.Application;
import com.app.Job_Portal_API.entity.Job;
import com.app.Job_Portal_API.service.ApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/applications")
public class ApplicationController {
    private final ApplicationService applicationService;


    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PreAuthorize("hasRole('CANDIDATE')")
    @PostMapping("/{jobId}")
    public ResponseEntity<String> applyToJob (@PathVariable Long jobId ,@AuthenticationPrincipal UserDetails userDetails){
        applicationService.applyToJob(jobId, userDetails.getUsername());
        return ResponseEntity.ok("Applied to Job Successfully");
    }

    @PreAuthorize("hasRole('CANDIDATE')")
    @GetMapping("/my")
    public ResponseEntity<List<Application>> getMyApplication(@AuthenticationPrincipal UserDetails userDetails){
        List<Application> applicationList = applicationService.getMyApplications(userDetails.getUsername());
        return ResponseEntity.ok().body(applicationList);
    }

    @PreAuthorize("hasRole('EMPLOYER')")
    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<Application>> getAllJobApplications(@PathVariable Long jobId){
        List<Application> applicantList = applicationService.getApplicantsForJob(jobId);
        return ResponseEntity.ok().body(applicantList);
    }
}
