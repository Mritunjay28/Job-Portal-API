package com.app.Job_Portal_API.controller;

import com.app.Job_Portal_API.dto.AuthRequest;
import com.app.Job_Portal_API.dto.JobRequest;
import com.app.Job_Portal_API.entity.Job;
import com.app.Job_Portal_API.service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/jobs")
public class JobController {
    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PreAuthorize("hasRole('EMPLOYER')")
    @PostMapping()
    public ResponseEntity<String> createJob( @RequestBody JobRequest jobDetail,
                                             @AuthenticationPrincipal UserDetails userDetails){
        jobService.createJob(jobDetail, userDetails.getUsername());
        return ResponseEntity.ok("Job Created Successfully");
    }


    @GetMapping()
    public ResponseEntity<List<Job>> getAllJobs(){
        List<Job> jobList = jobService.getAllJobs();
        return ResponseEntity.ok().body(jobList);
    }

    @PreAuthorize("hasRole('EMPLOYER')")
    @GetMapping("/my")
    public ResponseEntity<List<Job>> getMyJob(@AuthenticationPrincipal UserDetails userDetails){
        List<Job> jobList = jobService.getMyJobs(userDetails.getUsername());
        return ResponseEntity.ok().body(jobList);
    }

    @PreAuthorize("hasRole('EMPLOYER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id){
       jobService.deleteJob(id);
        return ResponseEntity.ok("Job Deleted Successfully");
    }




}
