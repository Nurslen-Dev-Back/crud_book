package com.example.First_Projekt.exeptions;

public class NotFound extends RuntimeException {
    public NotFound(String message) {
        super(message);
    }
}
