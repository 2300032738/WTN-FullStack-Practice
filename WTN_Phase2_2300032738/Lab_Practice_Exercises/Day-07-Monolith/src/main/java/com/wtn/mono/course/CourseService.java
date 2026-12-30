package com.wtn.mono.course;

import com.wtn.mono.department.DepartmentService;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.*;

@Service
public class CourseService {
    private final DepartmentService department;
    private final Map<Long, Course> data = new LinkedHashMap<>();
    private long next = 1;
    public CourseService(DepartmentService department) { this.department = department; }

    public synchronized Course add(Course x) {
        department.get(x.departmentId());
        Course saved = new Course(next++, x.title(), x.departmentId());
        data.put(saved.id(), saved);
        return saved;
    }

    public synchronized Course get(Long id) {
        Course x = data.get(id);
        if (x == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found");
        return x;
    }

    public synchronized List<Course> all() { return new ArrayList<>(data.values()); }
}
