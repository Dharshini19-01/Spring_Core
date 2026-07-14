package com.studentmanagement.service.Impl;

import com.studentmanagement.dto.StudentDTO;
import com.studentmanagement.exception.CourseNotFoundException;
import com.studentmanagement.exception.StudentNotFoundException;
import com.studentmanagement.model.Course;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.CourseRepository;
import com.studentmanagement.repository.StudentRepository;
import com.studentmanagement.service.StudentService;
import com.studentmanagement.util.StudentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

//@RequiredArgsConstructor
@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private /*final */StudentRepository studentRepository;
    @Autowired
    private /*final*/ StudentMapper studentMapper;


    @Value("${student.not.found}")
    private String studentNotFound;

    @Override
    public void save(StudentDTO studentDTO) {
        Student student=studentMapper.toEntity(studentDTO);
        studentRepository.save(student);
    }

    @Override
    public void update(int studentId, String courseName) {
        Student student=studentRepository.findWithCourse(studentId);
        if(Objects.isNull(student)){
            throw new StudentNotFoundException((studentNotFound));
        }
        studentRepository.update(studentId,courseName);
    }



    @Override
    public StudentDTO findById(Integer studentId) {
        Student student=studentRepository.findById(studentId);
        if(Objects.isNull(student)){
            throw new StudentNotFoundException(studentNotFound);
        }
        return studentMapper.toDto(student);
    }

    @Override
    public List<StudentDTO> findAll() {
        List<Student> students=studentRepository.findAll();
        return students.stream().map(studentMapper::toDto).collect(Collectors.toList());

    }

    @Override
    public Student deleteById(Integer studentId) {
        Student student=studentRepository.findById(studentId);
        if(Objects.isNull(student)){
            throw new StudentNotFoundException("not found");
        }
        studentRepository.deleteById(studentId);
        return student;
    }
}
