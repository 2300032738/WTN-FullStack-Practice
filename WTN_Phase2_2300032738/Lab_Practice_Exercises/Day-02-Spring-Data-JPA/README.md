# Day-02-Spring-Data-JPA

## Run
Requires Java 17+ and Maven. Requires MySQL; set the DB_PASSWORD environment variable if your root password is not `root`.

    mvn spring-boot:run

Import postman_collection.json into Postman and run POST first. If you delete and recreate, use the new id.

## Explain it
An @Entity maps to a table. JpaRepository supplies save, findAll, findById and deleteById. Spring builds queries from method names such as findByMarksGreaterThan.
