# Day-01-Spring-REST

## Run
Requires Java 17+ and Maven.

    mvn spring-boot:run

Import postman_collection.json into Postman and run POST first. If you delete and recreate, use the new id.

## Explain it
@RestController handles HTTP and returns JSON. GET reads, POST creates, PUT replaces, DELETE removes. The controller calls a service, which keeps data in a map (lost on restart).
