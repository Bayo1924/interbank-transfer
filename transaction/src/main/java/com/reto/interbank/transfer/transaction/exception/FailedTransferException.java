package com.reto.interbank.transfer.transaction.exception;

public class FailedTransferException extends RuntimeException {
    public FailedTransferException(String message) {
        super(message);
    }
}
