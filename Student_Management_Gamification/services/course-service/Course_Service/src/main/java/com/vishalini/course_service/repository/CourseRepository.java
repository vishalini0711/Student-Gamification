package com.vishalini.course_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vishalini.course_service.entity.Course;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {
    List<Course> findAll();
    Course findCourseById(Integer id);
}