package com.wtn.student;

import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class StudentService {
    private final Map<Long, Student> students = new LinkedHashMap<>();
    private long nextId = 1;

    public synchronized List<Student> findAll() { return new ArrayList<>(students.values()); }

    public synchronized Student findById(Long id) {
        Student s = students.get(id);
        if (s == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
        return s;
    }

    public synchronized Student create(Student s) {
        s.setStudentId(nextId++);
        students.put(s.getStudentId(), s);
        return s;
    }

    public synchronized Student update(Long id, Student s) {
        findById(id);
        s.setStudentId(id);
        students.put(id, s);
        return s;
    }

    public synchronized void delete(Long id) {
        findById(id);
        students.remove(id);
    }
}
