package com.wtn.student;


public class DuplicateStudentException extends RuntimeException {
    public DuplicateStudentException(String email) { super("Email already registered: " + email); }
}
