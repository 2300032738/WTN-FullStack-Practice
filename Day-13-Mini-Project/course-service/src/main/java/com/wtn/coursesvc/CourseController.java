package com.wtn.coursesvc;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;
    public CourseController(CourseService service) { this.service = service; }
    @GetMapping public List<Course> all() { return service.all(); }
    @GetMapping("/{id}") public Course get(@PathVariable Long id) { return service.get(id); }
    @PostMapping public Course add(@RequestBody Course x) { return service.add(x); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
