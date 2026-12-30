package com.wtn.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(DepartmentRepository departments, CourseRepository courses) {
        return args -> {
            if (departments.count() == 0) {
                departments.save(new Department("CSE"));
                departments.save(new Department("ECE"));
            }
            if (courses.count() == 0) {
                courses.save(new Course("Java"));
                courses.save(new Course("Databases"));
            }
        };
    }
}
