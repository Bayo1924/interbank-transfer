package com.reto.interbank.transfer.account.exception;

public class InsufficientFoundsException extends RuntimeException {
    public InsufficientFoundsException(String message) {
        super(message);
    }
}
