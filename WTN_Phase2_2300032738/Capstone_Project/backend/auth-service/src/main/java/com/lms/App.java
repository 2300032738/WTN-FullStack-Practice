package com.lms;
import jakarta.persistence.*;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Value;

@SpringBootApplication @RestController
public class App {
  public static void main(String[] a) { SpringApplication.run(App.class, a); }
  static void need(boolean ok) { if (!ok) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not allowed"); }
  final Accounts repo;
  @Value("${jwt.secret}") String secret;
  App(Accounts r) { repo = r; }
  record Req(String name, String email, String password, String role) {}
  @PostMapping("/auth/register") Map<String,Object> register(@RequestBody Req r) {
    need("STUDENT".equals(r.role()) || "INSTRUCTOR".equals(r.role()));
    if (repo.findByEmail(r.email()) != null) throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
    return token(repo.save(account(r.name(), r.email(), r.password(), r.role())));
  }
  @PostMapping("/auth/login") Map<String,Object> login(@RequestBody Req r) {
    var a = repo.findByEmail(r.email());
    if (a == null || !BCrypt.checkpw(r.password(), a.hash)) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Wrong email or password");
    return token(a);
  }
  static Account account(String name, String email, String pw, String role) {
    var a = new Account(); a.name = name; a.email = email; a.hash = BCrypt.hashpw(pw, BCrypt.gensalt()); a.role = role; return a;
  }
  Map<String,Object> token(Account a) {
    var t = io.jsonwebtoken.Jwts.builder().subject("" + a.id).claim("role", a.role)
      .expiration(new Date(System.currentTimeMillis() + 86400000))
      .signWith(io.jsonwebtoken.security.Keys.hmacShaKeyFor(secret.getBytes())).compact();
    return Map.of("token", t, "role", a.role, "name", a.name);
  }
  @org.springframework.context.annotation.Bean CommandLineRunner admin() {
    return x -> { if (repo.findByEmail("admin@lms.com") == null) repo.save(account("Admin", "admin@lms.com", "root", "ADMIN")); };
  }
}
@Entity class Account { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String name, hash, role; @Column(unique=true) public String email; }
interface Accounts extends JpaRepository<Account,Long> { Account findByEmail(String email); }
