package com.app.Job_Portal_API.service;

import com.app.Job_Portal_API.dto.JobRequest;
import com.app.Job_Portal_API.entity.Job;
import com.app.Job_Portal_API.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    // createJob(JobRequest request, String username) — save a new job
    //getAllJobs() — return all jobs
    //getMyJobs(String username) — jobs posted by this user
    //deleteJob(Long id) — delete by id

    public Job createJob(JobRequest request, String username){
        // title, description, salary, requiredCandidates, criteria
        Job newjob = Job.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .salary(request.getSalary())
                .criteria(request.getCriteria())
                .requiredCandidate(request.getRequiredCandidate())
                .postedBy(username)
                .build();

        jobRepository.save(newjob);
        return newjob;
    }

    public List<Job> getAllJobs(){
        return jobRepository.findAll();
    }

    public List<Job> getMyJobs(String username){
        return jobRepository.findByPostedBy(username);
    }

    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }


}
