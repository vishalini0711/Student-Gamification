package com.vishalini.Student_Service.service.impl;

import com.vishalini.Student_Service.entity.StudentEntity;
import com.vishalini.Student_Service.repository.StudentRepository;
import com.vishalini.Student_Service.request.Student;
import com.vishalini.Student_Service.service.StudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentImpl implements StudentService {
    @Autowired
    private StudentRepository studrepo;
    @Override
    public Student addStudents(@RequestBody Student student) {
        StudentEntity s = new StudentEntity();
        s.setDept(student.getDept());
        s.setDob(student.getDob());
        s.setName(student.getName());
        s.setPhonon(student.getPhonon());
        s.setEmail(student.getEmail());
        studrepo.save(s);
        Student s1 = new Student();
        BeanUtils.copyProperties(s,s1);
        return s1;
    }
    @Override
    public List<Student> getStudents(){
        List<StudentEntity> allStudents = studrepo.findAll();

        List<Student> dtoList = allStudents.stream().map(entity -> {
            Student s = new Student();
            s.setEmail(entity.getEmail());
            s.setDept(entity.getDept());
            s.setDob(entity.getDob());
            s.setName(entity.getName());
            s.setPhonon(entity.getPhonon());
            return s;
        }).toList();

        return dtoList;
    }
    @Override
   public List<Student> getStudentById(Integer studentId){
       Optional<StudentEntity> studById =studrepo.findById(studentId);
       if(studById.isPresent()) {
           List<Student> list1 = studById.stream().map(entity -> {
               Student s = new Student();
               s.setName(entity.getName());
               s.setDept(entity.getDept());
               s.setDob(entity.getDob());
               s.setEmail(entity.getEmail());
               s.setPhonon(entity.getPhonon());
               return s;
           }).toList();
           return list1;
       }else{
           return new ArrayList<>();
       }

   }
   @Override
   public Student updateStudent(Integer studentId, Student student){
       StudentEntity updateStudent = studrepo.findById(studentId)
               .orElseThrow(() -> new RuntimeException("Student not found"));
       updateStudent.setDept(student.getDept());
       updateStudent.setDob(student.getDob());
       updateStudent.setName(student.getName());
       updateStudent.setPhonon(student.getPhonon());
       updateStudent.setEmail(student.getEmail());
       studrepo.save(updateStudent);
       Student s1 = new Student();
       BeanUtils.copyProperties(updateStudent,s1);
       return s1;
   }

   @Override
    public Student searchStudent(String name){
        StudentEntity searchStud = studrepo.findStudentByName(name);
        Student s1 = new Student();
        BeanUtils.copyProperties(searchStud,s1);
        return s1;
   }
}
