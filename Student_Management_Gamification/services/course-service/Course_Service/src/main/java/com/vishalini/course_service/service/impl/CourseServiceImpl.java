package com.vishalini.course_service.service.impl;

import com.vishalini.course_service.dto.CourseRequest;
import com.vishalini.course_service.entity.Course;
import com.vishalini.course_service.repository.CourseRepository;
import com.vishalini.course_service.service.CourseService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {
    @Autowired
    private CourseRepository courseRepo;
     public CourseRequest createCourse(CourseRequest courseRequest){
         Course c = new Course();
         c.setCourseDescription(courseRequest.getCourseDescription());
         c.setCourseName(courseRequest.getCourseName());
         c.setDuration(courseRequest.getDuration());
         c.setInstructor(courseRequest.getInstructor());
         courseRepo.save(c);
         CourseRequest c1 = new CourseRequest();
         BeanUtils.copyProperties(c,c1);
         return c1;
     }

    @Override
    public List<CourseRequest> getAllCourse() {
        List<Course> allCourses = courseRepo.findAll();
        List<CourseRequest> courseRequests = new ArrayList<>();
        for (Course course : allCourses) {
            CourseRequest c = new CourseRequest();
            c.setCourseDescription(course.getCourseDescription());
            c.setCourseName(course.getCourseName());
            c.setDuration(course.getDuration());
            c.setInstructor(course.getInstructor());
            courseRequests.add(c);
        }
        return courseRequests ;
    }

    @Override
    public CourseRequest getCourseById(Integer id) {
        Course getCourses = courseRepo.findCourseById(id);
            CourseRequest c = new CourseRequest();
            c.setInstructor(getCourses.getInstructor());
            c.setCourseName(getCourses.getCourseName());
            c.setCourseDescription(getCourses.getCourseDescription());
            c.setDuration(getCourses.getDuration());
            c.setId(getCourses.getId());
            return c;
        }

    @Override
    public CourseRequest updateCourseById(CourseRequest courseRequest) {
        Course getCourses = courseRepo.findCourseById(courseRequest.getId());
        getCourses.setInstructor(courseRequest.getInstructor());
        getCourses.setCourseName(courseRequest.getCourseName());
        getCourses.setCourseDescription(courseRequest.getCourseDescription());
        getCourses.setDuration(courseRequest.getDuration());
        Course updatedCourse = courseRepo.save(getCourses);
        CourseRequest response = new CourseRequest();
        BeanUtils.copyProperties(updatedCourse,response);
        return response;
    }

    @Override
    public String deleteCourseById(Integer id) {
        Course courseById = courseRepo.findCourseById(id);
        courseRepo.delete(courseById);
        return "Course Deleted";
    }
}
