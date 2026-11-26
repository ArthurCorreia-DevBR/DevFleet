package com.devfleet.trip.exception;

public class TripNotFound extends RuntimeException {
    public TripNotFound(String message) {
        super(message);
    }
}
