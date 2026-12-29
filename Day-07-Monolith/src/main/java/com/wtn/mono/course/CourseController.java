package com.wtn.mono.course;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService service;
    public CourseController(CourseService service) { this.service = service; }
    @PostMapping public Course add(@RequestBody Course x) { return service.add(x); }
    @GetMapping public List<Course> all() { return service.all(); }
    @GetMapping("/{id}") public Course get(@PathVariable Long id) { return service.get(id); }
}
