CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;
-- Run after starting the app (tables are created by Hibernate)
SHOW TABLES;
SELECT * FROM student;
SELECT * FROM department;
SELECT * FROM address;
SELECT * FROM course;
SELECT * FROM student_courses;
