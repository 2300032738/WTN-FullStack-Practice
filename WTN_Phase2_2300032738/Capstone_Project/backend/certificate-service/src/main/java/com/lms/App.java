package com.lms;
import jakarta.persistence.*;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;

@SpringBootApplication @RestController
public class App {
  public static void main(String[] a) { SpringApplication.run(App.class, a); }
  static void need(boolean ok) { if (!ok) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not allowed"); }
  @org.springframework.context.annotation.Bean @org.springframework.cloud.client.loadbalancer.LoadBalanced
  static org.springframework.web.client.RestClient.Builder rest() { return org.springframework.web.client.RestClient.builder(); }
  final Certs repo; final org.springframework.web.client.RestClient.Builder http;
  App(Certs r, org.springframework.web.client.RestClient.Builder h) { repo = r; http = h; }
  <T> T get(String url, Long uid, Class<T> type) { return http.build().get().uri(url).header("X-User-Id", "" + uid).retrieve().body(type); }
  @PostMapping("/certificates/{courseId}") Cert issue(@RequestHeader("X-User-Id") Long uid, @PathVariable Long courseId, @RequestBody Map<String,String> body) {
    var old = repo.findByStudentIdAndCourseId(uid, courseId);
    if (old != null) return old;
    var e = get("http://enrollment-service/enrollments/" + courseId, uid, Map.class);
    need((int) e.get("progress") == 100 && get("http://assessment-service/assessments/passed/" + courseId, uid, Boolean.class));
    var c = new Cert(); c.studentId = uid; c.courseId = courseId; c.studentName = body.get("name"); c.courseTitle = body.get("title"); c.code = UUID.randomUUID().toString();
    return repo.save(c); }
  @GetMapping("/certificates/verify/{code}") Cert verify(@PathVariable String code) { return repo.findByCode(code); }
  @GetMapping(value="/certificates/{code}/pdf", produces="application/pdf") byte[] pdf(@PathVariable String code) {
    var c = repo.findByCode(code); var out = new java.io.ByteArrayOutputStream(); var d = new Document(PageSize.A4.rotate());
    PdfWriter.getInstance(d, out); d.open();
    for (var line : List.of("Certificate of Completion", c.studentName, "has completed " + c.courseTitle, "Verification code: " + c.code)) {
      var p = new Paragraph(line, FontFactory.getFont(FontFactory.HELVETICA, 22)); p.setAlignment(Element.ALIGN_CENTER); p.setSpacingBefore(50); d.add(p); }
    d.close(); return out.toByteArray(); }
}
@Entity class Cert { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long studentId, courseId; public String studentName, courseTitle, code; }
interface Certs extends JpaRepository<Cert,Long> { Cert findByStudentIdAndCourseId(Long s, Long c); Cert findByCode(String code); }
