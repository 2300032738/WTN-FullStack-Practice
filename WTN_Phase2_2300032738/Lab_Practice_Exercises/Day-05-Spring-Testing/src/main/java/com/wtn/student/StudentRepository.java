package com.wtn.student;

import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.domain.*;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Page<Student> findByDepartmentName(String name, Pageable pageable);
    List<Student> findByStudentName(String studentName);
    List<Student> findByMarksGreaterThan(Integer marks);

    @Query("select s from Student s where s.marks = (select max(x.marks) from Student x)")
    List<Student> findToppers();

    @Query("select s from Student s join s.courses c where c.title = :title")
    List<Student> findByCourseTitle(@Param("title") String title);

    boolean existsByEmail(String email);
    boolean existsByEmailAndStudentIdNot(String email, Long studentId);
}
