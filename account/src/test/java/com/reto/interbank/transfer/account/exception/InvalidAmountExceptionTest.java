package com.reto.interbank.transfer.account.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("InvalidAmountException Tests")
class InvalidAmountExceptionTest {

    @Test
    @DisplayName("Constructor with message should create exception correctly")
    void constructorWithMessage_shouldCreateExceptionCorrectly() {
        String message = "Amount must be greater than zero";

        InvalidAmountException exception = new InvalidAmountException(message);

        assertThat(exception).isNotNull();
        assertThat(exception.getMessage()).isEqualTo(message);
        assertThat(exception.getCause()).isNull();
    }

    @Test
    @DisplayName("Constructor with message and cause should create exception correctly")
    void constructorWithMessageAndCause_shouldCreateExceptionCorrectly() {
        String message = "Amount must be greater than zero";
        RuntimeException cause = new RuntimeException("Root cause");

        InvalidAmountException exception = new InvalidAmountException(message, cause);

        assertThat(exception).isNotNull();
        assertThat(exception.getMessage()).isEqualTo(message);
        assertThat(exception.getCause()).isEqualTo(cause);
    }

    @Test
    @DisplayName("Exception should be instance of RuntimeException")
    void exceptionShouldBeInstanceOfRuntimeException() {
        String message = "Test message";

        InvalidAmountException exception = new InvalidAmountException(message);

        assertThat(exception).isInstanceOf(RuntimeException.class);
    }
}
