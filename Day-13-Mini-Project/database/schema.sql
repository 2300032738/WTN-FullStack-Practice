CREATE DATABASE IF NOT EXISTS studentdb;
CREATE DATABASE IF NOT EXISTS coursedb;
CREATE DATABASE IF NOT EXISTS marksdb;
-- Hibernate creates the tables. After testing:
SELECT * FROM studentdb.student;
SELECT * FROM coursedb.course;
SELECT * FROM marksdb.marks;
