package org.example.inventoryservicelogistics.exception;

public class NotFoundAvailablePlaceException extends RuntimeException {
    public NotFoundAvailablePlaceException(String message) {
        super(message);
    }
}
