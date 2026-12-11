package com.chirimo.wiremitbackend.service;

public class TransferConflictException extends RuntimeException {
    public TransferConflictException(String message){
        super(message);
    }
}
