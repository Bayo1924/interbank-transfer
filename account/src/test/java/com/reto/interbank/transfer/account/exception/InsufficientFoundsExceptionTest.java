package com.reto.interbank.transfer.account.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class InsufficientFoundsExceptionTest {

    @Test
    @DisplayName("Constructor should set message correctly")
    void constructorShouldSetMessageCorrectly() {
        String message = "Insufficient balance";

        InsufficientFoundsException exception = new InsufficientFoundsException(message);

        assertThat(exception.getMessage()).isEqualTo(message);
    }

    @Test
    @DisplayName("Exception should be instance of RuntimeException")
    void exceptionShouldBeInstanceOfRuntimeException() {
        String message = "Insufficient balance";

        InsufficientFoundsException exception = new InsufficientFoundsException(message);

        assertThat(exception).isInstanceOf(RuntimeException.class);
    }
}
