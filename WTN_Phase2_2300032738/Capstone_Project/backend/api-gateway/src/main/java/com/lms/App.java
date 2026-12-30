package com.lms;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.beans.factory.annotation.Value;
@SpringBootApplication
public class App {
  public static void main(String[] a) { SpringApplication.run(App.class, a); }
  @Bean GlobalFilter auth(@Value("${jwt.secret}") String secret) {
    var key = io.jsonwebtoken.security.Keys.hmacShaKeyFor(secret.getBytes());
    return (ex, chain) -> {
      var path = ex.getRequest().getPath().value();
      var req = ex.getRequest().mutate().headers(h -> { h.remove("X-User-Id"); h.remove("X-Role"); });
      boolean open = path.endsWith("/auth/login") || path.endsWith("/auth/register") || path.contains("/certificates/verify/");
      if (!open) try {
        var token = ex.getRequest().getHeaders().getFirst("Authorization").substring(7);
        var c = io.jsonwebtoken.Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
        req.header("X-User-Id", c.getSubject()).header("X-Role", c.get("role", String.class));
      } catch (Exception e) {
        ex.getResponse().setStatusCode(org.springframework.http.HttpStatus.UNAUTHORIZED);
        return ex.getResponse().setComplete();
      }
      return chain.filter(ex.mutate().request(req.build()).build());
    };
  }
}
