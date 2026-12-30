package com.wtn.studentsvc;

import jakarta.persistence.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service
public class StudentService {
    private final StudentRepository repo;
    private final StudentEventProducer events;

    public StudentService(StudentRepository repo, StudentEventProducer events) {
        this.repo = repo;
        this.events = events;
    }

    public List<Student> all() { return repo.findAll(); }

    public Student get(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    public Student add(Student x) {
        x.setId(null);
        Student saved = repo.save(x);
        events.registered(saved);
        return saved;
    }

    public void delete(Long id) { repo.delete(get(id)); }
}
