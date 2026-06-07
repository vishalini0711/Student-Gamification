package com.vishalini.Student_Service.repository;

import com.vishalini.Student_Service.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity,Integer>{

    List<StudentEntity> findAll();

    Optional<StudentEntity> findById(Integer id);

    StudentEntity findStudentByName(String name);
}
