package com.wtn.markssvc;

import jakarta.persistence.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service
public class MarksService {
    private final MarksRepository repo;

    public MarksService(MarksRepository repo) {
        this.repo = repo;
    }

    public List<Marks> all() { return repo.findAll(); }

    public Marks get(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Marks not found"));
    }

    public Marks add(Marks x) {
        x.setId(null);
        Marks saved = repo.save(x);
        return saved;
    }

    public void delete(Long id) { repo.delete(get(id)); }
}
