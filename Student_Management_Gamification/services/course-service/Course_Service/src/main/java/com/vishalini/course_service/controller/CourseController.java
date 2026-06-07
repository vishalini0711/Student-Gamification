package com.vishalini.course_service.controller;

import com.vishalini.course_service.dto.CourseRequest;
import com.vishalini.course_service.entity.Course;
import com.vishalini.course_service.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {
    @Autowired
    public CourseService courseService;
    @PostMapping(value = "/createCourse")
    public CourseRequest createCourse(@RequestBody CourseRequest course){
       return courseService.createCourse(course);
    }

    @GetMapping(value ="/getCourse")
    public List<CourseRequest> getAllCourse(){
       return courseService.getAllCourse();
    }
    @GetMapping(value = "/getCourseById{id}")
    public CourseRequest getCourseById(@RequestParam Integer id){
         return courseService.getCourseById(id);
    }

    @PostMapping(value = "/updateCourse{id}")
    public CourseRequest updateCourseById(@RequestParam Integer id ,@RequestBody CourseRequest course){
        return courseService.updateCourseById(course);
    }

    public String deleteCourseById(@RequestParam Integer id){
        return courseService.deleteCourseById(id);
    }
}
