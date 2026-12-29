# Day-12-Kafka

Start Kafka with `docker compose up -d`. student-service creates the student-events topic and publishes; marks-service consumes and creates a pending marks record.

## Run
Needs Java 17+, Maven and MySQL (set DB_PASSWORD if not `root`). Docker is used for Kafka.
Run `mvn spring-boot:run` in a separate terminal for each, in this order: eureka-server, course-service, student-service, marks-service, api-gateway.
Then import postman_collection.json.
