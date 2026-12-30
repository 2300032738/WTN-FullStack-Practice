# Day-05-Spring-Testing

## Run
Requires Java 17+ and Maven. Requires MySQL; set the DB_PASSWORD environment variable if your root password is not `root`.

    mvn spring-boot:run

Import postman_collection.json into Postman and run POST first. If you delete and recreate, use the new id.

## Explain it
Unit tests mock the repositories with Mockito. MockMvc integration tests use an in-memory H2 database. Run `mvn test`.
