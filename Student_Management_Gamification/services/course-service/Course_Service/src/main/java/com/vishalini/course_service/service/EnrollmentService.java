package com.vishalini.course_service.service;

import com.vishalini.course_service.dto.EnrollmentRequest;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

public interface EnrollmentService {
    EnrollmentRequest enrollStudent(EnrollmentRequest enrollmentRequest);
    List<EnrollmentRequest> getAllEnrollStudent();
    EnrollmentRequest getEnrollStudentById(Integer studentId);
    EnrollmentRequest updateStatus(Integer studentId, EnrollmentRequest enrollmentRequest);
}
