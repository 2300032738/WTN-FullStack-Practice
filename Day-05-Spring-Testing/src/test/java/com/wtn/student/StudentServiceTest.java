package com.wtn.student;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock StudentRepository repo;
    @Mock DepartmentRepository departments;
    @Mock CourseRepository courses;
    @InjectMocks StudentService service;

    private Student sample() {
        Student s = new Student();
        s.setStudentName("Asha");
        s.setEmail("asha@example.com");
        s.setMarks(85);
        return s;
    }

    @Test
    void createsStudent() {
        Student s = sample();
        when(repo.save(s)).thenReturn(s);
        assertEquals("Asha", service.create(s).getStudentName());
        verify(repo).save(s);
    }

    @Test
    void retrievesStudent() {
        when(repo.findById(1L)).thenReturn(Optional.of(sample()));
        assertEquals(85, service.findById(1L).getMarks());
    }

    @Test
    void throwsWhenStudentMissing() {
        when(repo.findById(9L)).thenReturn(Optional.empty());
        assertThrows(StudentNotFoundException.class, () -> service.findById(9L));
    }

    @Test
    void deletesStudent() {
        when(repo.findById(1L)).thenReturn(Optional.of(sample()));
        service.delete(1L);
        verify(repo).deleteById(1L);
    }
}
