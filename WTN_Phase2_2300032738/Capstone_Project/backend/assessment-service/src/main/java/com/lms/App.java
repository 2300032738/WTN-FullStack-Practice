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
  final Tasks tasks; final Subs subs;
  App(Tasks t, Subs s) { tasks = t; subs = s; }
  @PostMapping("/assessments") Task add(@RequestHeader("X-Role") String role, @RequestBody Task t) { need(role.equals("INSTRUCTOR")); t.id = null; return tasks.save(t); }
  @GetMapping("/assessments/course/{courseId}") List<Task> list(@PathVariable Long courseId) { return tasks.findByCourseId(courseId); }
  @PostMapping("/assessments/{id}/submit") Sub submit(@RequestHeader("X-User-Id") Long uid, @RequestHeader("X-Role") String role, @PathVariable Long id, @RequestBody Map<String,String> body) {
    need(role.equals("STUDENT"));
    var t = tasks.findById(id).orElseThrow();
    var s = subs.findByTaskIdAndStudentId(id, uid);
    if (s == null) { s = new Sub(); s.taskId = id; s.studentId = uid; s.courseId = t.courseId; }
    s.answer = body.get("answer");
    s.score = t.type.equals("QUIZ") ? (t.correctAnswer.trim().equalsIgnoreCase(s.answer.trim()) ? 100 : 0) : null;
    return subs.save(s); }
  @GetMapping("/assessments/{id}/submissions") List<Sub> all(@RequestHeader("X-Role") String role, @PathVariable Long id) { need(role.equals("INSTRUCTOR")); return subs.findByTaskId(id); }
  @PutMapping("/assessments/submissions/{id}/grade/{score}") Sub grade(@RequestHeader("X-Role") String role, @PathVariable Long id, @PathVariable int score) {
    need(role.equals("INSTRUCTOR") && score >= 0 && score <= 100); var s = subs.findById(id).orElseThrow(); s.score = score; return subs.save(s); }
  @GetMapping("/assessments/passed/{courseId}") boolean passed(@RequestHeader("X-User-Id") Long uid, @PathVariable Long courseId) {
    return tasks.findByCourseId(courseId).stream().allMatch(t -> { var s = subs.findByTaskIdAndStudentId(t.id, uid); return s != null && s.score != null && s.score >= 60; }); }
}
@Entity class Task { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long courseId; public String type, question;
  @com.fasterxml.jackson.annotation.JsonProperty(access=com.fasterxml.jackson.annotation.JsonProperty.Access.WRITE_ONLY) public String correctAnswer; }
@Entity class Sub { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long taskId, studentId, courseId; @Column(length=5000) public String answer; public Integer score; }
interface Tasks extends JpaRepository<Task,Long> { List<Task> findByCourseId(Long c); }
interface Subs extends JpaRepository<Sub,Long> { Sub findByTaskIdAndStudentId(Long t, Long s); List<Sub> findByTaskId(Long t); }
