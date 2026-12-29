package com.wtn.mono.marks;

import com.wtn.mono.student.StudentService;
import com.wtn.mono.course.CourseService;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.*;

@Service
public class MarksService {
    private final StudentService student;
    private final CourseService course;
    private final Map<Long, Marks> data = new LinkedHashMap<>();
    private long next = 1;
    public MarksService(StudentService student, CourseService course) { this.student = student; this.course = course; }

    public synchronized Marks add(Marks x) {
        student.get(x.studentId());
        course.get(x.courseId());
        Marks saved = new Marks(next++, x.studentId(), x.courseId(), x.score());
        data.put(saved.id(), saved);
        return saved;
    }

    public synchronized Marks get(Long id) {
        Marks x = data.get(id);
        if (x == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Marks not found");
        return x;
    }

    public synchronized List<Marks> all() { return new ArrayList<>(data.values()); }
}
