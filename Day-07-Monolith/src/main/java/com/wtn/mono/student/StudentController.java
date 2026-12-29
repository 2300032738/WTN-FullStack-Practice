package com.wtn.mono.student;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }
    @PostMapping public Student add(@RequestBody Student x) { return service.add(x); }
    @GetMapping public List<Student> all() { return service.all(); }
    @GetMapping("/{id}") public Student get(@PathVariable Long id) { return service.get(id); }
}
