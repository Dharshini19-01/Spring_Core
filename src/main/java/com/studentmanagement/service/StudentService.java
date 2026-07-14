package com.studentmanagement.service;

import com.studentmanagement.dto.StudentDTO;
import com.studentmanagement.model.Student;

import java.util.List;

public interface StudentService {
    void save(StudentDTO studentDTO);

    void update(int studentId, String courseName);


    StudentDTO findById(Integer studentId);

    List<StudentDTO> findAll();

    Student deleteById(Integer studentId);
}
