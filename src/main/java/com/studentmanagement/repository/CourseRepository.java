package com.studentmanagement.repository;

import com.studentmanagement.model.Course;
import java.util.List;

public interface CourseRepository {

    Course findById(Integer courseId);

    List<Course> findAll();
}
