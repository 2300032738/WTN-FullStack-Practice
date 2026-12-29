package com.wtn.studentsvc;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Bean;
import org.apache.kafka.clients.admin.NewTopic;

@Component
public class StudentEventProducer {
    private final KafkaTemplate<String, String> kafka;
    public StudentEventProducer(KafkaTemplate<String, String> kafka) { this.kafka = kafka; }

    @Bean
    NewTopic studentEvents() { return new NewTopic("student-events", 1, (short) 1); }

    public void registered(Student s) {
        kafka.send("student-events", s.getId() + "," + s.getCourseId());
    }
}
