package com.app.Job_Portal_API.service;

import com.app.Job_Portal_API.entity.Application;
import com.app.Job_Portal_API.entity.Job;
import com.app.Job_Portal_API.repository.ApplicationRepository;
import com.app.Job_Portal_API.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;

    public ApplicationService(ApplicationRepository applicationRepository, JobRepository jobRepository) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
    }

    public Application applyToJob(Long jobId, String username){
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new RuntimeException("Job not found"));
        Application application = Application.builder()
                .job(job)
                .appliedBy(username)
                .build();
        return applicationRepository.save(application);

    }

    public List<Application> getMyApplications(String username){
        return applicationRepository.findByAppliedBy(username);
    }

    public List<Application> getApplicantsForJob(Long jobId){
        return applicationRepository.findByJobId(jobId);
    }


}
