package com.wtn.student;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.*;

@Entity
public class Department {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long departmentId;
    private String name;
    @OneToMany(mappedBy = "department") @JsonIgnore
    private List<Student> students = new ArrayList<>();
    public Department() {}
    public Department(String name) { this.name = name; }
    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long id) { this.departmentId = id; }
    public String getName() { return name; }
}
