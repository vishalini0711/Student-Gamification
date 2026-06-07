package com.vishalini.course_service.service;

import com.vishalini.course_service.dto.CourseRequest;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

public interface CourseService {
   CourseRequest createCourse(CourseRequest course);
   List<CourseRequest> getAllCourse();
   CourseRequest getCourseById(Integer id);
   CourseRequest updateCourseById(CourseRequest id);
   String deleteCourseById(Integer id);
}
