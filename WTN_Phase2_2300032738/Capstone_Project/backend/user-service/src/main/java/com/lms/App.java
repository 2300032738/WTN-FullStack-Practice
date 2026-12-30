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
  final Profiles repo;
  App(Profiles r) { repo = r; }
  @GetMapping("/users/me") Profile me(@RequestHeader("X-User-Id") Long uid) { return repo.findById(uid).orElse(new Profile()); }
  @PutMapping("/users/me") Profile save(@RequestHeader("X-User-Id") Long uid, @RequestBody Profile p) { p.userId = uid; return repo.save(p); }
  @GetMapping("/users") List<Profile> all(@RequestHeader("X-Role") String role) { need(role.equals("ADMIN")); return repo.findAll(); }
}
@Entity class Profile { @Id public Long userId; public String fullName, phone, bio; }
interface Profiles extends JpaRepository<Profile,Long> {}
