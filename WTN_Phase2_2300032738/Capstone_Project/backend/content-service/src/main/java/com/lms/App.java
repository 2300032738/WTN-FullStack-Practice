package com.lms;
import jakarta.persistence.*;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;

@SpringBootApplication @RestController
public class App {
  public static void main(String[] a) { SpringApplication.run(App.class, a); }
  static void need(boolean ok) { if (!ok) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not allowed"); }
  final Contents repo;
  App(Contents r) { repo = r; }
  @PostMapping("/content/course/{courseId}") Content upload(@RequestHeader("X-Role") String role, @PathVariable Long courseId, @RequestParam MultipartFile file) throws Exception {
    need(role.equals("INSTRUCTOR"));
    var dir = Files.createDirectories(Path.of("uploads"));
    var c = new Content(); c.courseId = courseId; c.name = file.getOriginalFilename(); c.type = file.getContentType(); c.stored = UUID.randomUUID().toString();
    Files.copy(file.getInputStream(), dir.resolve(c.stored));
    return repo.save(c); }
  @GetMapping("/content/course/{courseId}") List<Content> list(@PathVariable Long courseId) { return repo.findByCourseId(courseId); }
  @GetMapping("/content/file/{id}") ResponseEntity<org.springframework.core.io.Resource> file(@PathVariable Long id) {
    var c = repo.findById(id).orElseThrow();
    return ResponseEntity.ok().header("Content-Type", c.type).body(new org.springframework.core.io.FileSystemResource("uploads/" + c.stored)); }
}
@Entity class Content { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long courseId; public String name, type, stored; }
interface Contents extends JpaRepository<Content,Long> { List<Content> findByCourseId(Long c); }
