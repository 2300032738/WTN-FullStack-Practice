# Day-04-Exception-Handling

## Run
Requires Java 17+ and Maven. Requires MySQL; set the DB_PASSWORD environment variable if your root password is not `root`.

    mvn spring-boot:run

Import postman_collection.json into Postman and run POST first. If you delete and recreate, use the new id.

## Explain it
@Valid checks the request body. @ControllerAdvice turns exceptions into 400, 404 or 409 responses.
