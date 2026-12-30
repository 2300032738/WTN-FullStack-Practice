package com.wtn.mono.marks;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/marks")
public class MarksController {
    private final MarksService service;
    public MarksController(MarksService service) { this.service = service; }
    @PostMapping public Marks add(@RequestBody Marks x) { return service.add(x); }
    @GetMapping public List<Marks> all() { return service.all(); }
    @GetMapping("/{id}") public Marks get(@PathVariable Long id) { return service.get(id); }
}
