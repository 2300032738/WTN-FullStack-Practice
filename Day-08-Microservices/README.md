# Day-08-Microservices

Three independent applications, each with its own database. Test each on its own port.

## Run
Needs Java 17+, Maven and MySQL (set DB_PASSWORD if not `root`).
Run `mvn spring-boot:run` in a separate terminal for each, in this order: course-service, student-service, marks-service.
Then import postman_collection.json.
