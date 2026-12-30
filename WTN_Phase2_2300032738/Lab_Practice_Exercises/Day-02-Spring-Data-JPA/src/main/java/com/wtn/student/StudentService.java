package com.wtn.student;

import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) { this.repo = repo; }

    public List<Student> findAll() { return repo.findAll(); }

    public Student findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    public Student create(Student s) {
        s.setStudentId(null);
        return repo.save(s);
    }

    public Student update(Long id, Student s) {
        Student old = findById(id);
        old.setStudentName(s.getStudentName());
        old.setDepartment(s.getDepartment());
        old.setEmail(s.getEmail());
        old.setMarks(s.getMarks());
        return repo.save(old);
    }

    public void delete(Long id) {
        findById(id);
        repo.deleteById(id);
    }

    public List<Student> byName(String name) { return repo.findByStudentName(name); }
    public List<Student> marksAbove(Integer marks) { return repo.findByMarksGreaterThan(marks); }

    public List<Student> byDepartment(String department) { return repo.findByDepartment(department); }
}
