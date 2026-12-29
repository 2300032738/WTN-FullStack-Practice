package com.wtn.studentsvc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock StudentRepository repo;
    @Mock StudentEventProducer events;
    @InjectMocks StudentService service;

    @Test
    void savesAndPublishes() {
        Student s = new Student();
        when(repo.save(s)).thenReturn(s);
        assertSame(s, service.add(s));
        verify(events).registered(s);
    }
}
