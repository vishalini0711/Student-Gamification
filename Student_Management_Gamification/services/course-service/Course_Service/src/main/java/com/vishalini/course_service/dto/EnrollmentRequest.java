package com.vishalini.course_service.dto;

import lombok.Data;

import java.util.Date;
@Data
public class EnrollmentRequest {
    private Integer studentId;
    private Integer courseId;
    private String status;
    private Date enrollDate;
}
