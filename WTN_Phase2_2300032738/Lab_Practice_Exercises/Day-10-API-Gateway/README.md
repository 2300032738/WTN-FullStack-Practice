# Day-10-API-Gateway

The gateway on 8080 routes by path to services found in Eureka (lb://). Compare http://localhost:8081/api/students (direct) with http://localhost:8080/api/students (gateway).

## Run
Needs Java 17+, Maven and MySQL (set DB_PASSWORD if not `root`).
Run `mvn spring-boot:run` in a separate terminal for each, in this order: eureka-server, course-service, student-service, marks-service, api-gateway.
Then import postman_collection.json.
