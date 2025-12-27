package com.atg.exception;

public class TimetableConflictException extends RuntimeException {
    public TimetableConflictException(String message) {
        super(message);
    }
}
