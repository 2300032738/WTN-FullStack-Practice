# Day-09-Eureka-Feign

Services register with Eureka (http://localhost:8761). OpenFeign calls course-service by name and Spring Cloud LoadBalancer picks an instance.

## Run
Needs Java 17+, Maven and MySQL (set DB_PASSWORD if not `root`).
Run `mvn spring-boot:run` in a separate terminal for each, in this order: eureka-server, course-service, student-service, marks-service.
Then import postman_collection.json.
