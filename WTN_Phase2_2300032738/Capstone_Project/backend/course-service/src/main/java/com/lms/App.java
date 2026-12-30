package com.lms;
import jakarta.persistence.*;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@SpringBootApplication @RestController
public class App {
  public static void main(String[] a) { SpringApplication.run(App.class, a); }
  static void need(boolean ok) { if (!ok) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not allowed"); }
  final Courses courses; final Reviews reviews;
  App(Courses c, Reviews r) { courses = c; reviews = r; }
  @GetMapping("/courses") List<Course> all() { return courses.findAll(); }
  @PostMapping("/courses") Course add(@RequestHeader("X-User-Id") Long uid, @RequestHeader("X-Role") String role, @RequestBody Course c) { need(role.equals("INSTRUCTOR")); c.id = null; c.instructorId = uid; return courses.save(c); }
  @PutMapping("/courses/{id}") Course edit(@RequestHeader("X-User-Id") Long uid, @PathVariable Long id, @RequestBody Course c) {
    var old = courses.findById(id).orElseThrow(); need(old.instructorId.equals(uid)); c.id = id; c.instructorId = uid; return courses.save(c); }
  @DeleteMapping("/courses/{id}") void del(@RequestHeader("X-User-Id") Long uid, @RequestHeader("X-Role") String role, @PathVariable Long id) {
    var c = courses.findById(id).orElseThrow(); need(role.equals("ADMIN") || c.instructorId.equals(uid)); courses.delete(c); }
  @GetMapping("/courses/{id}/reviews") List<Review> list(@PathVariable Long id) { return reviews.findByCourseId(id); }
  @PostMapping("/courses/{id}/reviews") Review review(@RequestHeader("X-User-Id") Long uid, @RequestHeader("X-Role") String role, @PathVariable Long id, @RequestBody Review r) {
    need(role.equals("STUDENT") && r.rating >= 1 && r.rating <= 5); r.id = null; r.courseId = id; r.studentId = uid; return reviews.save(r); }
}
@Entity class Course { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String title, description; public Long instructorId; }
@Entity class Review { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long courseId, studentId; public int rating; public String comment; }
interface Courses extends JpaRepository<Course,Long> {}
interface Reviews extends JpaRepository<Review,Long> { List<Review> findByCourseId(Long courseId); }
