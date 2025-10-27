package com.reto.interbank.transfer.account.dto.response;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ErrorResponseTest {

    @Test
    @DisplayName("Builder should create ErrorResponse correctly")
    void builder_shouldCreateErrorResponseCorrectly() {
        LocalDateTime timestamp = LocalDateTime.now();
        int status = 404;
        String error = "Not Found";
        String message = "Resource not found";
        String path = "/api/v1/account/123";
        List<String> details = Arrays.asList("Account ID 123 does not exist");

        ErrorResponse response = ErrorResponse.builder()
                .timestamp(timestamp)
                .status(status)
                .error(error)
                .message(message)
                .path(path)
                .details(details)
                .build();

        assertThat(response.getTimestamp()).isEqualTo(timestamp);
        assertThat(response.getStatus()).isEqualTo(status);
        assertThat(response.getError()).isEqualTo(error);
        assertThat(response.getMessage()).isEqualTo(message);
        assertThat(response.getPath()).isEqualTo(path);
        assertThat(response.getDetails()).isEqualTo(details);
    }

    @Test
    @DisplayName("All args constructor should work correctly")
    void allArgsConstructor_shouldWorkCorrectly() {
        LocalDateTime timestamp = LocalDateTime.of(2023, 12, 1, 10, 30, 0);
        int status = 400;
        String error = "Bad Request";
        String message = "Invalid input";
        String path = "/api/v1/account";
        List<String> details = Arrays.asList("Name is required", "Balance must be positive");

        ErrorResponse response = new ErrorResponse(timestamp, status, error, message, path, details);

        assertThat(response.getTimestamp()).isEqualTo(timestamp);
        assertThat(response.getStatus()).isEqualTo(status);
        assertThat(response.getError()).isEqualTo(error);
        assertThat(response.getMessage()).isEqualTo(message);
        assertThat(response.getPath()).isEqualTo(path);
        assertThat(response.getDetails()).isEqualTo(details);
    }

}
