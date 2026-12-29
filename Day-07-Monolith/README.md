# Day 7: Monolith
Run `mvn spring-boot:run` (port 8080). POST in this order:
1. /departments `{"name":"CSE"}`
2. /courses `{"title":"Java","departmentId":1}`
3. /students `{"name":"Asha","departmentId":1}`
4. /marks `{"studentId":1,"courseId":1,"score":85}`

## Dependencies
Course -> Department, Student -> Department, Marks -> Student and Course.

## Architecture
```mermaid
flowchart TD
  Client --> App
  subgraph App[One Spring Boot application]
    Marks --> Student --> Department
    Marks --> Course --> Department
  end
  App --> DB[(One data store: in memory here)]
```

## Monolith vs microservices
| Point | Monolith | Microservices |
|---|---|---|
| Deployment | One unit | Each service separately |
| Data | Shared | One database per service |
| Calls | Method calls | Network (REST, events) |
| Scaling | Whole application | Only the busy service |
| Failure | Can stop everything | Can be isolated |
| Complexity | Low | Higher |
