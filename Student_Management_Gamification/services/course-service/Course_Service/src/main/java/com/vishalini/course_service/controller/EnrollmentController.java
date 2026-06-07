package com.vishalini.course_service.controller;

import com.vishalini.course_service.dto.EnrollmentRequest;
import com.vishalini.course_service.service.EnrollmentService;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EnrollmentController {
    @Autowired
    public EnrollmentService enrollmentService;
    @PostMapping("courses/enroll")
    public EnrollmentRequest enrollStudent(@RequestBody EnrollmentRequest enrollmentRequest){
        return enrollmentService.enrollStudent(enrollmentRequest);
    }

    @GetMapping("courses/getAllEnrollStudent")
    public List<EnrollmentRequest> getAllEnrollStudent(){
        return enrollmentService.getAllEnrollStudent();
    }

    @GetMapping("courses/student/{studentId}")
    public EnrollmentRequest getEnrollStudentById(@RequestParam Integer studentId){
        return enrollmentService.getEnrollStudentById(studentId);
    }

    @PutMapping("courses/enrollment/{studentId}/status")
    public EnrollmentRequest updateStatus(@RequestParam Integer studentId ,@RequestBody EnrollmentRequest enrollmentRequest){
        return enrollmentService.updateStatus(studentId,enrollmentRequest);
    }
}
