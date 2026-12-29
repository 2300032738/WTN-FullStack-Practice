package com.wtn.student;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) { this.service = service; }

    @GetMapping
    public List<Student> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public Student one(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@Valid @RequestBody Student s) { return service.create(s); }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @Valid @RequestBody Student s) { return service.update(id, s); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }

    @GetMapping("/name/{name}")
    public List<Student> byName(@PathVariable String name) { return service.byName(name); }

    @GetMapping("/marks-above/{marks}")
    public List<Student> above(@PathVariable Integer marks) { return service.marksAbove(marks); }

    @GetMapping("/page")
    public Page<Student> page(Pageable pageable) { return service.page(pageable); }

    @GetMapping("/department/{name}")
    public Page<Student> byDepartment(@PathVariable String name, Pageable pageable) { return service.byDepartment(name, pageable); }

    @GetMapping("/toppers")
    public List<Student> toppers() { return service.toppers(); }

    @GetMapping("/course/{title}")
    public List<Student> byCourse(@PathVariable String title) { return service.byCourse(title); }
}
