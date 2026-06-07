package com.vishalini.Student_Service.service;

import com.vishalini.Student_Service.request.Student;

import java.util.List;

public interface StudentService {
    Student addStudents(Student student);
    List<Student> getStudents();
    List<Student>getStudentById(Integer id);
    Student updateStudent(Integer StudentId,Student student);
    Student searchStudent(String name);
}
