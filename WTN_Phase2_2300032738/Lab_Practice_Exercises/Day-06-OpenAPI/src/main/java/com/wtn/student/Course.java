package com.wtn.student;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.*;

@Entity
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;
    private String title;
    @ManyToMany(mappedBy = "courses") @JsonIgnore
    private Set<Student> students = new HashSet<>();
    public Course() {}
    public Course(String title) { this.title = title; }
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long id) { this.courseId = id; }
    public String getTitle() { return title; }
}
