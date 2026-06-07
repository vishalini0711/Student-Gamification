package com.vishalini.Student_Service.controller;
import com.vishalini.Student_Service.entity.StudentEntity;
import com.vishalini.Student_Service.repository.StudentRepository;
import com.vishalini.Student_Service.request.Student;
import com.vishalini.Student_Service.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentRepository studrepo;
    @Autowired
    private StudentService studentService;
    @PostMapping(value = "/addStudents",
    produces = "application/json")
    public Student addStudents(@RequestBody Student student){
        return studentService.addStudents(student);
    }
    @GetMapping(value = "/getStudents", produces = "application/json")
    public List<Student> getStudents() {
        return studentService.getStudents();
    }
   @GetMapping(value = "/getStudents/{studentId}", produces = "application/json")
    public List<Student> getStudentById( @PathVariable Integer studentId){
        return studentService.getStudentById( studentId);
    }
    @PutMapping(value="/updatestudent/{studentId}", produces = "application/json")
    public Student updateStudent(@PathVariable Integer studentId, @RequestBody Student student){
        return studentService.updateStudent(studentId,student);
        }
        @DeleteMapping("/deleteStudent{studentId}")
        public String deleteStudent(@PathVariable Integer studentId){
            StudentEntity deleteId = studrepo.findById(studentId)
                    .orElseThrow(() -> new RuntimeException("Student not found"));
                studrepo.delete(deleteId);
            return "Student Deleted";
        }
        @PostMapping("/searchStudent/{name}")
        public Student searchStudent(@PathVariable String name){
        return studentService.searchStudent(name);
        }
    }

