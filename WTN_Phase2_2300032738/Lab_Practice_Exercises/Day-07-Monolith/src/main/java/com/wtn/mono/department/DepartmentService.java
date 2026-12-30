package com.wtn.mono.department;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.*;

@Service
public class DepartmentService {
    private final Map<Long, Department> data = new LinkedHashMap<>();
    private long next = 1;

    public synchronized Department add(Department x) {
        Department saved = new Department(next++, x.name());
        data.put(saved.id(), saved);
        return saved;
    }

    public synchronized Department get(Long id) {
        Department x = data.get(id);
        if (x == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found");
        return x;
    }

    public synchronized List<Department> all() { return new ArrayList<>(data.values()); }
}
