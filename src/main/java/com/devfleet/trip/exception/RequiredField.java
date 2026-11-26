package com.devfleet.trip.exception;

public class RequiredField extends RuntimeException {
    public RequiredField(String message) {
        super(message);
    }
}
