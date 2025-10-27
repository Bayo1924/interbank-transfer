package com.reto.interbank.transfer.transaction.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransactionNotFoundExceptionTest {

    @Test
    void testTransactionNotFoundExceptionWithMessage() {
        String message = "Transaction with ID 123 not found";
        TransactionNotFoundException exception = new TransactionNotFoundException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testTransactionNotFoundExceptionWithEmptyMessage() {
        String message = "";
        TransactionNotFoundException exception = new TransactionNotFoundException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testTransactionNotFoundExceptionWithNullMessage() {
        TransactionNotFoundException exception = new TransactionNotFoundException(null);
        
        assertNotNull(exception);
        assertNull(exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testTransactionNotFoundExceptionInheritance() {
        String message = "Test message";
        TransactionNotFoundException exception = new TransactionNotFoundException(message);
        
        assertTrue(exception instanceof RuntimeException);
        assertTrue(exception instanceof Exception);
        assertTrue(exception instanceof Throwable);
    }

    @Test
    void testTransactionNotFoundExceptionToString() {
        String message = "Transaction not found";
        TransactionNotFoundException exception = new TransactionNotFoundException(message);
        
        String toString = exception.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("TransactionNotFoundException"));
        assertTrue(toString.contains(message));
    }

    @Test
    void testTransactionNotFoundExceptionStackTrace() {
        String message = "Transaction not found";
        TransactionNotFoundException exception = new TransactionNotFoundException(message);
        
        StackTraceElement[] stackTrace = exception.getStackTrace();
        assertNotNull(stackTrace);
        assertTrue(stackTrace.length > 0);
    }

    @Test
    void testTransactionNotFoundExceptionWithDifferentMessages() {
        String[] messages = {
            "Transaction with ID 123 not found",
            "No transaction found for the given criteria",
            "Transaction has been deleted",
            "Transaction is not accessible",
            "Invalid transaction reference",
            "Transaction expired"
        };

        for (String message : messages) {
            TransactionNotFoundException exception = new TransactionNotFoundException(message);
            assertEquals(message, exception.getMessage());
        }
    }

    @Test
    void testTransactionNotFoundExceptionThrowing() {
        String message = "Test exception";
        
        assertThrows(TransactionNotFoundException.class, () -> {
            throw new TransactionNotFoundException(message);
        });
    }

    @Test
    void testTransactionNotFoundExceptionCatching() {
        String message = "Test exception";
        String caughtMessage = null;
        
        try {
            throw new TransactionNotFoundException(message);
        } catch (TransactionNotFoundException e) {
            caughtMessage = e.getMessage();
        }
        
        assertEquals(message, caughtMessage);
    }

    @Test
    void testTransactionNotFoundExceptionWithLongMessage() {
        StringBuilder longMessage = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            longMessage.append("This is a very long error message about transaction not found. ");
        }
        
        TransactionNotFoundException exception = new TransactionNotFoundException(longMessage.toString());
        assertEquals(longMessage.toString(), exception.getMessage());
    }

    @Test
    void testTransactionNotFoundExceptionWithSpecialCharacters() {
        String message = "Transaction not found: ID=123, Type=TRANSFER, Status=PENDING, Amount=$100.50";
        TransactionNotFoundException exception = new TransactionNotFoundException(message);
        
        assertEquals(message, exception.getMessage());
    }

    @Test
    void testTransactionNotFoundExceptionWithUnicodeCharacters() {
        String message = "Transacción no encontrada: ID=123, Tipo=TRANSFERENCIA, Estado=PENDIENTE, Monto=$100.50";
        TransactionNotFoundException exception = new TransactionNotFoundException(message);
        
        assertEquals(message, exception.getMessage());
    }

}
