package com.wtn.studentsvc;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class StudentCourseController {
    private final StudentService service;
    private final CourseClient courses;
    public StudentCourseController(StudentService service, CourseClient courses) {
        this.service = service;
        this.courses = courses;
    }

    @GetMapping("/api/students/{id}/course")
    @CircuitBreaker(name = "courseService", fallbackMethod = "fallback")
    public Map<String, Object> studentCourse(@PathVariable Long id) {
        return Map.of("student", service.get(id), "course", courses.get(service.get(id).getCourseId()));
    }

    Map<String, Object> fallback(Long id, Throwable error) {
        return Map.of("student", service.get(id), "course", "Course service is unavailable");
    }
}
