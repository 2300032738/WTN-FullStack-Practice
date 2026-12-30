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
  @org.springframework.context.annotation.Bean @org.springframework.cloud.client.loadbalancer.LoadBalanced
  static org.springframework.web.client.RestClient.Builder rest() { return org.springframework.web.client.RestClient.builder(); }
  final Enrollments repo; final org.springframework.web.client.RestClient.Builder http;
  App(Enrollments r, org.springframework.web.client.RestClient.Builder h) { repo = r; http = h; }
  @PostMapping("/enrollments/{courseId}") Enrollment enroll(@RequestHeader("X-User-Id") Long uid, @RequestHeader("X-Role") String role, @PathVariable Long courseId) {
    need(role.equals("STUDENT"));
    var e = repo.findByStudentIdAndCourseId(uid, courseId);
    if (e == null) { e = new Enrollment(); e.studentId = uid; e.courseId = courseId; repo.save(e); }
    return e; }
  @GetMapping("/enrollments") List<Enrollment> mine(@RequestHeader("X-User-Id") Long uid) { return repo.findByStudentId(uid); }
  @GetMapping("/enrollments/{courseId}") Enrollment one(@RequestHeader("X-User-Id") Long uid, @PathVariable Long courseId) {
    var e = repo.findByStudentIdAndCourseId(uid, courseId); need(e != null); return e; }
  @PostMapping("/enrollments/{courseId}/complete/{contentId}") Enrollment done(@RequestHeader("X-User-Id") Long uid, @PathVariable Long courseId, @PathVariable Long contentId) {
    var e = one(uid, courseId);
    var items = http.build().get().uri("http://content-service/content/course/" + courseId).retrieve()
      .body(new org.springframework.core.ParameterizedTypeReference<List<Map<String,Object>>>() {});
    var ids = items.stream().map(i -> ((Number) i.get("id")).longValue()).toList();
    need(ids.contains(contentId));
    e.completed.add(contentId);
    e.progress = (int) (100 * ids.stream().filter(e.completed::contains).count() / ids.size());
    return repo.save(e); }
}
@Entity class Enrollment { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long studentId, courseId; public int progress;
  @ElementCollection(fetch=FetchType.EAGER) public Set<Long> completed = new HashSet<>(); }
interface Enrollments extends JpaRepository<Enrollment,Long> { List<Enrollment> findByStudentId(Long s); Enrollment findByStudentIdAndCourseId(Long s, Long c); }
