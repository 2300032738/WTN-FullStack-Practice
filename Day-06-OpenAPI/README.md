# Day-06-OpenAPI

## Run
Requires Java 17+ and Maven. Requires MySQL; set the DB_PASSWORD environment variable if your root password is not `root`.

    mvn spring-boot:run

Import postman_collection.json into Postman and run POST first. If you delete and recreate, use the new id.

## Explain it
Springdoc builds the API description. Open http://localhost:8080/swagger-ui.html and use Try it out.
