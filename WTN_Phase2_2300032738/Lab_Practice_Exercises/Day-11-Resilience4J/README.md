# Day-11-Resilience4J

Stop course-service and call GET /api/students/1/course at least 5 times: you get the fallback and the circuit goes CLOSED -> OPEN. After 10s it is HALF_OPEN; restart course-service (allow time for Eureka) and successful calls close it. Watch http://localhost:8081/actuator/circuitbreakers

## Run
Needs Java 17+, Maven and MySQL (set DB_PASSWORD if not `root`).
Run `mvn spring-boot:run` in a separate terminal for each, in this order: eureka-server, course-service, student-service, marks-service, api-gateway.
Then import postman_collection.json.
