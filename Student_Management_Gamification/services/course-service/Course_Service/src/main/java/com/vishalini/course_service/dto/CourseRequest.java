package com.vishalini.course_service.dto;

import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Data;

@Data
public class CourseRequest {
    private Integer id;
    private String courseName;
    private String courseDescription;
    private String instructor;
    private String duration;
}
