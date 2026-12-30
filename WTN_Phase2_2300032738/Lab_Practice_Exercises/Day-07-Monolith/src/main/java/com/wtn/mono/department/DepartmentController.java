package com.wtn.mono.department;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    private final DepartmentService service;
    public DepartmentController(DepartmentService service) { this.service = service; }
    @PostMapping public Department add(@RequestBody Department x) { return service.add(x); }
    @GetMapping public List<Department> all() { return service.all(); }
    @GetMapping("/{id}") public Department get(@PathVariable Long id) { return service.get(id); }
}
