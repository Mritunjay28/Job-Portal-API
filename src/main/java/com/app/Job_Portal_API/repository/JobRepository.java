package com.app.Job_Portal_API.repository;

import com.app.Job_Portal_API.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByPostedBy(String username);
}
