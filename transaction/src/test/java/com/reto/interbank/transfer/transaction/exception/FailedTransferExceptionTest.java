package com.reto.interbank.transfer.transaction.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FailedTransferExceptionTest {

    @Test
    void testFailedTransferExceptionWithMessage() {
        String message = "Transfer failed due to insufficient funds";
        FailedTransferException exception = new FailedTransferException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testFailedTransferExceptionWithEmptyMessage() {
        String message = "";
        FailedTransferException exception = new FailedTransferException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testFailedTransferExceptionWithNullMessage() {
        FailedTransferException exception = new FailedTransferException(null);
        
        assertNotNull(exception);
        assertNull(exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testFailedTransferExceptionInheritance() {
        String message = "Test message";
        FailedTransferException exception = new FailedTransferException(message);
        
        assertTrue(exception instanceof RuntimeException);
        assertTrue(exception instanceof Exception);
        assertTrue(exception instanceof Throwable);
    }

    @Test
    void testFailedTransferExceptionToString() {
        String message = "Transfer failed";
        FailedTransferException exception = new FailedTransferException(message);
        
        String toString = exception.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("FailedTransferException"));
        assertTrue(toString.contains(message));
    }

    @Test
    void testFailedTransferExceptionStackTrace() {
        String message = "Transfer failed";
        FailedTransferException exception = new FailedTransferException(message);
        
        StackTraceElement[] stackTrace = exception.getStackTrace();
        assertNotNull(stackTrace);
        assertTrue(stackTrace.length > 0);
    }

    @Test
    void testFailedTransferExceptionWithDifferentMessages() {
        String[] messages = {
            "Insufficient funds",
            "Account not found",
            "Invalid account number",
            "Transfer limit exceeded",
            "Network error",
            "Service unavailable"
        };

        for (String message : messages) {
            FailedTransferException exception = new FailedTransferException(message);
            assertEquals(message, exception.getMessage());
        }
    }

    @Test
    void testFailedTransferExceptionThrowing() {
        String message = "Test exception";
        
        assertThrows(FailedTransferException.class, () -> {
            throw new FailedTransferException(message);
        });
    }

    @Test
    void testFailedTransferExceptionCatching() {
        String message = "Test exception";
        String caughtMessage = null;
        
        try {
            throw new FailedTransferException(message);
        } catch (FailedTransferException e) {
            caughtMessage = e.getMessage();
        }
        
        assertEquals(message, caughtMessage);
    }

    @Test
    void testFailedTransferExceptionWithLongMessage() {
        StringBuilder longMessage = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            longMessage.append("This is a very long error message. ");
        }
        
        FailedTransferException exception = new FailedTransferException(longMessage.toString());
        assertEquals(longMessage.toString(), exception.getMessage());
    }

}
