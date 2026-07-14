package com.studentmanagement.model;

import com.studentmanagement.enums.Specialization;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@Entity
@Table(name="department_table")
public class Department {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Specialization name;

    @OneToMany(mappedBy = "department",cascade = CascadeType.ALL)
    private List<Student> students=new ArrayList<>();


}
