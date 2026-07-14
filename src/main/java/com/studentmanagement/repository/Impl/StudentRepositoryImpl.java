package com.studentmanagement.repository.Impl;

import com.studentmanagement.enums.Gender;
import com.studentmanagement.enums.Specialization;
import com.studentmanagement.exception.StudentNotFoundException;
import com.studentmanagement.model.Address;
import com.studentmanagement.model.Course;
import com.studentmanagement.enums.CourseType;
import com.studentmanagement.model.Department;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;
import com.studentmanagement.util.InputUtil;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;


@Repository
public class StudentRepositoryImpl implements StudentRepository {
    @Autowired
    private SessionFactory sessionFactory;
    Scanner sc=new Scanner(System.in);

    @Override
    public void save(Student student) {
        try(Session session=sessionFactory.openSession()){
            Transaction tx=session.beginTransaction();
            session.persist(student);
            tx.commit();
        }
    }

    @Override
    public void update(int studentId, String courseName) {
        try(Session session=sessionFactory.openSession()){
            Transaction tx = session.beginTransaction();
            Student student=session.find(Student.class,studentId);
            if(Objects.nonNull(student)){
                student.getCourses().stream()
                        .findFirst()
                        .ifPresent(course -> course.setCourseName(courseName));
                session.merge(student);
            }
            tx.commit();
        }


    }

    @Override
    public void deleteById(Integer studentId) {
        try (Session session=sessionFactory.openSession()){
            Transaction transaction=session.beginTransaction();
            Student student=session.find(Student.class,studentId);
            student.getCourses().stream()
                    .filter(course -> course.getId()== InputUtil.acceptStudentIdToOperate(sc))
                    .findFirst().ifPresent(session::remove);
            session.remove(student);
            transaction.commit();
        }
    }

    @Override
    public Student findById(Integer studentId) {
        try(Session session=sessionFactory.openSession()){
            return session.find(Student.class, studentId);
        }
    }

    @Override
    public List<Student> findAll() {
        try(Session session = sessionFactory.openSession()){
            return session.createQuery("from Student", Student.class).list();
        }
    }

    @Override
    public Student findWithCourse(Integer studentId) {
        try(Session session=sessionFactory.openSession()){
            Student student= session.find(Student.class,studentId);
            if(Objects.nonNull(student)){
                Hibernate.initialize(student.getCourses());
            }
            return student;
        }
    }
}
