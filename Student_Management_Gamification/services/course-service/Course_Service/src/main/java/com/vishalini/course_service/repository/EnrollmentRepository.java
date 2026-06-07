package com.vishalini.course_service.repository;
import com.vishalini.course_service.dto.EnrollmentRequest;
import com.vishalini.course_service.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {
      List<Enrollment> findAll();
      Enrollment findByStudentId(Integer id);

}
