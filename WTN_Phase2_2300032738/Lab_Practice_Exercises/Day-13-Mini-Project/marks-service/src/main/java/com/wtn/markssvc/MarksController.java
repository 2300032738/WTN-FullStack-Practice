package com.wtn.markssvc;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/marks")
public class MarksController {
    private final MarksService service;
    public MarksController(MarksService service) { this.service = service; }
    @GetMapping public List<Marks> all() { return service.all(); }
    @GetMapping("/{id}") public Marks get(@PathVariable Long id) { return service.get(id); }
    @PostMapping public Marks add(@RequestBody Marks x) { return service.add(x); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
