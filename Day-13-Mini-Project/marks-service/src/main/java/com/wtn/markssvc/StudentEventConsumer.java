package com.wtn.markssvc;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class StudentEventConsumer {
    private final MarksRepository repo;
    public StudentEventConsumer(MarksRepository repo) { this.repo = repo; }

    @KafkaListener(topics = "student-events")
    public void onRegistration(String event) {
        System.out.println("Student registered: " + event);
        String[] parts = event.split(",");
        Marks m = new Marks();
        m.setStudentId(Long.valueOf(parts[0]));
        if (!"null".equals(parts[1])) m.setCourseId(Long.valueOf(parts[1]));
        repo.save(m); // score stays empty until it is entered
    }
}
