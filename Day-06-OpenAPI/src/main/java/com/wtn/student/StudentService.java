package com.wtn.student;

import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;

@Service
public class StudentService {
    private final StudentRepository repo;
    private final DepartmentRepository departments;
    private final CourseRepository courses;

    public StudentService(StudentRepository repo, DepartmentRepository departments, CourseRepository courses) {
        this.repo = repo;
        this.departments = departments;
        this.courses = courses;
    }

    public List<Student> findAll() { return repo.findAll(); }

    public Student findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student create(Student s) {
        s.setStudentId(null);
        if (s.getMarks() == null || s.getMarks() < 0 || s.getMarks() > 100)
            throw new InvalidMarksException();
        if (repo.existsByEmail(s.getEmail())) throw new DuplicateStudentException(s.getEmail());
        link(s);
        return repo.save(s);
    }

    public Student update(Long id, Student s) {
        Student old = findById(id);
        if (s.getMarks() == null || s.getMarks() < 0 || s.getMarks() > 100)
            throw new InvalidMarksException();
        if (repo.existsByEmailAndStudentIdNot(s.getEmail(), id)) throw new DuplicateStudentException(s.getEmail());
        link(s);
        old.setStudentName(s.getStudentName());
        old.setDepartment(s.getDepartment());
        old.setEmail(s.getEmail());
        old.setMarks(s.getMarks());
        old.setAddress(s.getAddress());
        old.setCourses(s.getCourses());
        return repo.save(old);
    }

    public void delete(Long id) {
        findById(id);
        repo.deleteById(id);
    }

    public List<Student> byName(String name) { return repo.findByStudentName(name); }
    public List<Student> marksAbove(Integer marks) { return repo.findByMarksGreaterThan(marks); }

    public Page<Student> page(Pageable pageable) { return repo.findAll(pageable); }
    public Page<Student> byDepartment(String name, Pageable pageable) { return repo.findByDepartmentName(name, pageable); }
    public List<Student> toppers() { return repo.findToppers(); }
    public List<Student> byCourse(String title) { return repo.findByCourseTitle(title); }

    // Replace the ids sent by the client with the stored records
    private void link(Student s) {
        if (s.getDepartment() != null)
            s.setDepartment(departments.findById(s.getDepartment().getDepartmentId())
                .orElseThrow(() -> new IllegalArgumentException("Unknown department")));
        Set<Course> found = new HashSet<>();
        for (Course c : s.getCourses())
            found.add(courses.findById(c.getCourseId())
                .orElseThrow(() -> new IllegalArgumentException("Unknown course")));
        s.setCourses(found);
    }
}
