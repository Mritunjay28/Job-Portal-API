package com.app.Job_Portal_API.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private Double salary;

    private Integer requiredCandidate;

    private String criteria;

    private String postedBy;

    @JsonIgnore
    @OneToMany(mappedBy = "job" ,fetch = FetchType.LAZY)
    private List<Application> applications ;

}
