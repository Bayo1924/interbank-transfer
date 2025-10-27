package com.reto.interbank.transfer.account.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AccountNotFoundExceptionTest {

    @Test
    @DisplayName("Constructor should set message correctly")
    void constructorShouldSetMessageCorrectly() {
        String message = "Account not found";

        AccountNotFoundException exception = new AccountNotFoundException(message);

        assertThat(exception.getMessage()).isEqualTo(message);
    }

    @Test
    @DisplayName("Exception should be instance of RuntimeException")
    void exceptionShouldBeInstanceOfRuntimeException() {
        String message = "Account not found";

        AccountNotFoundException exception = new AccountNotFoundException(message);

        assertThat(exception).isInstanceOf(RuntimeException.class);
    }
}
