package com.wtn.studentsvc;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }
    @GetMapping public List<Student> all() { return service.all(); }
    @GetMapping("/{id}") public Student get(@PathVariable Long id) { return service.get(id); }
    @PostMapping public Student add(@RequestBody Student x) { return service.add(x); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
