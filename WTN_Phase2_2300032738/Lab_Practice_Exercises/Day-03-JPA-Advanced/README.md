# Day-03-JPA-Advanced

## Run
Requires Java 17+ and Maven. Requires MySQL; set the DB_PASSWORD environment variable if your root password is not `root`.

    mvn spring-boot:run

Import postman_collection.json into Postman and run POST first. If you delete and recreate, use the new id.

## Explain it
Pageable handles page and sort. Address is one-to-one, Department to Student is one-to-many, Student to Course is many-to-many (join table). JPQL queries entities, not tables.

Before running, reset the Day 2 data: `DROP DATABASE studentdb;` (this deletes the records).
findByDepartment is written as findByDepartmentName because department is now an entity.
