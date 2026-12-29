package com.wtn.student;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.*;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/students")
@Tag(name = "Students", description = "Student CRUD and search")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) { this.service = service; }

    @Operation(summary = "List all students")
    @GetMapping
    public List<Student> all() { return service.findAll(); }

    @Operation(summary = "Get a student by id")
    @ApiResponse(responseCode = "200")
    @ApiResponse(responseCode = "404")
    @GetMapping("/{id}")
    public Student one(@PathVariable Long id) { return service.findById(id); }

    @Operation(summary = "Create a student")
    @ApiResponse(responseCode = "201")
    @ApiResponse(responseCode = "400")
    @ApiResponse(responseCode = "409")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@Valid @RequestBody Student s) { return service.create(s); }

    @Operation(summary = "Update a student")
    @ApiResponse(responseCode = "200")
    @ApiResponse(responseCode = "400")
    @ApiResponse(responseCode = "404")
    @ApiResponse(responseCode = "409")
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @Valid @RequestBody Student s) { return service.update(id, s); }

    @Operation(summary = "Delete a student")
    @ApiResponse(responseCode = "204")
    @ApiResponse(responseCode = "404")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }

    @Operation(summary = "Find by name")
    @GetMapping("/name/{name}")
    public List<Student> byName(@PathVariable String name) { return service.byName(name); }

    @Operation(summary = "Find students scoring above a value")
    @GetMapping("/marks-above/{marks}")
    public List<Student> above(@PathVariable Integer marks) { return service.marksAbove(marks); }

    @Operation(summary = "Page and sort, e.g. ?page=0&size=5&sort=marks,desc")
    @GetMapping("/page")
    public Page<Student> page(Pageable pageable) { return service.page(pageable); }

    @Operation(summary = "Find by department, paged")
    @GetMapping("/department/{name}")
    public Page<Student> byDepartment(@PathVariable String name, Pageable pageable) { return service.byDepartment(name, pageable); }

    @Operation(summary = "Highest scorers")
    @GetMapping("/toppers")
    public List<Student> toppers() { return service.toppers(); }

    @Operation(summary = "Find by course title")
    @GetMapping("/course/{title}")
    public List<Student> byCourse(@PathVariable String title) { return service.byCourse(title); }
}
