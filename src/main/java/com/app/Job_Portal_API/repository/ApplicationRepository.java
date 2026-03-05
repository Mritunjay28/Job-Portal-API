package com.app.Job_Portal_API.repository;

import com.app.Job_Portal_API.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByAppliedBy(String username);
    List<Application> findByJobId(Long jobId);
}
