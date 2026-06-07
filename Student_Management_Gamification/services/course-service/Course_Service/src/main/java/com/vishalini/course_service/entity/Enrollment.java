package com.vishalini.course_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Enrollment {
     @Id
     @GeneratedValue
     private Integer id;
     private Integer studentId;
     private Integer courseId;
     private String status;
     private Date enrollDate;
}
