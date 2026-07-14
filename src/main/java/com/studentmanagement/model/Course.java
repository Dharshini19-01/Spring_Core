package com.studentmanagement.model;

import com.studentmanagement.enums.CourseType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.Audited;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@ToString
@Entity
@Table(name="course_table")
public class Course {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;
    @Column(nullable = false)
    private String courseName;
    @Column(nullable = false)
    private Double fee;
    @Column(nullable = false)
    private Integer duration;
    @Column(nullable = false)
    private LocalDate courseEnrollmentDate;
    @Enumerated(EnumType.STRING)
    private CourseType type;
    @ManyToMany(mappedBy = "courses")
    private Set<Student> students=new HashSet<>();


}
