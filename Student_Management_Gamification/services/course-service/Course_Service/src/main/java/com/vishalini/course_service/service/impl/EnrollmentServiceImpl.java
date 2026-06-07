package com.vishalini.course_service.service.impl;

import com.vishalini.course_service.dto.EnrollmentRequest;
import com.vishalini.course_service.entity.Enrollment;
import com.vishalini.course_service.repository.EnrollmentRepository;
import com.vishalini.course_service.service.EnrollmentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {
    @Autowired
    private EnrollmentRepository enrollmentRepo;
    public EnrollmentRequest enrollStudent(EnrollmentRequest enrollmentRequest){
        Enrollment e = new Enrollment();
        e.setEnrollDate(enrollmentRequest.getEnrollDate());
        e.setStudentId(enrollmentRequest.getStudentId());
        e.setStatus(enrollmentRequest.getStatus());
        e.setCourseId(enrollmentRequest.getCourseId());
        enrollmentRepo.save(e);
        EnrollmentRequest e1 = new EnrollmentRequest();
        BeanUtils.copyProperties(e,e1);
        return e1;
    }

    @Override
    public List<EnrollmentRequest> getAllEnrollStudent() {
        List<Enrollment> repoAll = enrollmentRepo.findAll();
        EnrollmentRequest e = new EnrollmentRequest();
        List<EnrollmentRequest> all = new ArrayList<>();
        for(Enrollment enrollmentRequest:repoAll){
            e.setEnrollDate(enrollmentRequest.getEnrollDate());
            e.setStudentId(enrollmentRequest.getStudentId());
            e.setStatus(enrollmentRequest.getStatus());
            e.setCourseId(enrollmentRequest.getCourseId());
            all.add(e);
        }
        return all;
    }

    @Override
    public EnrollmentRequest getEnrollStudentById(Integer studentId) {
        Enrollment byStudentId = enrollmentRepo.findByStudentId(studentId);
        EnrollmentRequest e = new EnrollmentRequest();
        e.setEnrollDate(byStudentId.getEnrollDate());
        e.setStudentId(byStudentId.getStudentId());
        e.setCourseId(byStudentId.getCourseId());
        e.setStatus(byStudentId.getStatus());
        return e;
    }

    @Override
    public EnrollmentRequest updateStatus(Integer studentId, EnrollmentRequest enrollmentRequest) {
        Enrollment enrollStudent = enrollmentRepo.findByStudentId(studentId);
        enrollStudent.setStatus(enrollmentRequest.getStatus());
        Enrollment save = enrollmentRepo.save(enrollStudent);
        EnrollmentRequest e = new EnrollmentRequest();
        BeanUtils.copyProperties(save,e);
        return e;
    }
}
