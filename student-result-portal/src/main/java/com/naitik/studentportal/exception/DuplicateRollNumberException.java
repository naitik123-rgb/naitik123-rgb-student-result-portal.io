package com.naitik.studentportal.exception;

public class DuplicateRollNumberException extends RuntimeException {
    public DuplicateRollNumberException(String rollNumber) {
        super("Student with roll number '" + rollNumber + "' already exists.");
    }
}
