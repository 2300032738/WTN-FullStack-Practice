```mermaid
flowchart LR
  Client --> G[API Gateway 8080]
  G --> S[Student 8081] & C[Course 8082] & M[Marks 8083]
  S -- Feign + circuit breaker --> C
  S -- student-events --> K[(Kafka)] --> M
  S --> SD[(studentdb)]
  C --> CD[(coursedb)]
  M --> MD[(marksdb)]
  S & C & M & G -. register .-> E[Eureka 8761]
```
