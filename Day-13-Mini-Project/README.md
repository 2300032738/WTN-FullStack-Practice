# Day-13-Mini-Project

Backend mini-project. Swagger UI is at /swagger-ui.html on ports 8081-8083. Run `mvn test` in student-service.

## Run
Needs Java 17+, Maven and MySQL (set DB_PASSWORD if not `root`). Docker is used for Kafka.
Run `mvn spring-boot:run` in a separate terminal for each, in this order: eureka-server, course-service, student-service, marks-service, api-gateway.
Then import postman_collection.json.
