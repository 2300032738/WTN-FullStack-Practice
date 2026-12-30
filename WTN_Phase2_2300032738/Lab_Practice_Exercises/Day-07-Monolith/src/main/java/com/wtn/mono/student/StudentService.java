package com.wtn.mono.student;

import com.wtn.mono.department.DepartmentService;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.*;

@Service
public class StudentService {
    private final DepartmentService department;
    private final Map<Long, Student> data = new LinkedHashMap<>();
    private long next = 1;
    public StudentService(DepartmentService department) { this.department = department; }

    public synchronized Student add(Student x) {
        department.get(x.departmentId());
        Student saved = new Student(next++, x.name(), x.departmentId());
        data.put(saved.id(), saved);
        return saved;
    }

    public synchronized Student get(Long id) {
        Student x = data.get(id);
        if (x == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
        return x;
    }

    public synchronized List<Student> all() { return new ArrayList<>(data.values()); }
}
