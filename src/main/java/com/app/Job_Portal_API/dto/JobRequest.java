package com.app.Job_Portal_API.dto;

import lombok.Data;

@Data
public class JobRequest {

    private String title;

    private String description;

    private Double salary;

    private Integer requiredCandidate;

    private String criteria;

}
