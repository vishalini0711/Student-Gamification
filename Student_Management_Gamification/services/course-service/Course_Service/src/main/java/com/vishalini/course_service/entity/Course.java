package com.vishalini.course_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Course {
    @Id
    @GeneratedValue
    private Integer id;
    private String courseName;
    private String courseDescription;
    private String instructor;
    private String duration;
}
