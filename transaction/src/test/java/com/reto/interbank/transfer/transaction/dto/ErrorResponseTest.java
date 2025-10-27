package com.reto.interbank.transfer.transaction.dto;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

class ErrorResponseTest {

    private ErrorResponse errorResponse;
    private LocalDateTime timestamp;
    private List<String> details;

    @BeforeEach
    void setUp() {
        timestamp = LocalDateTime.now();
        details = Arrays.asList("Error detail 1", "Error detail 2");
        
        errorResponse = ErrorResponse.builder()
                .timestamp(timestamp)
                .status(400)
                .error("Bad Request")
                .message("Validation failed")
                .path("/api/transfer")
                .details(details)
                .build();
    }

    @Test
    void testErrorResponseBuilder() {
        assertNotNull(errorResponse);
        assertEquals(timestamp, errorResponse.getTimestamp());
        assertEquals(400, errorResponse.getStatus());
        assertEquals("Bad Request", errorResponse.getError());
        assertEquals("Validation failed", errorResponse.getMessage());
        assertEquals("/api/transfer", errorResponse.getPath());
        assertEquals(details, errorResponse.getDetails());
    }

    @Test
    void testErrorResponseAllArgsConstructor() {
        ErrorResponse errorWithAllArgs = new ErrorResponse(
                timestamp,
                500,
                "Internal Server Error",
                "Something went wrong",
                "/api/error",
                details
        );

        assertEquals(timestamp, errorWithAllArgs.getTimestamp());
        assertEquals(500, errorWithAllArgs.getStatus());
        assertEquals("Internal Server Error", errorWithAllArgs.getError());
        assertEquals("Something went wrong", errorWithAllArgs.getMessage());
        assertEquals("/api/error", errorWithAllArgs.getPath());
        assertEquals(details, errorWithAllArgs.getDetails());
    }

    @Test
    void testErrorResponseWithNullDetails() {
        ErrorResponse errorWithNullDetails = ErrorResponse.builder()
                .timestamp(timestamp)
                .status(404)
                .error("Not Found")
                .message("Resource not found")
                .path("/api/notfound")
                .details(null)
                .build();

        assertNull(errorWithNullDetails.getDetails());
    }

    @Test
    void testErrorResponseWithEmptyDetails() {
        List<String> emptyDetails = Arrays.asList();
        ErrorResponse errorWithEmptyDetails = ErrorResponse.builder()
                .timestamp(timestamp)
                .status(200)
                .error("OK")
                .message("Success")
                .path("/api/success")
                .details(emptyDetails)
                .build();

        assertNotNull(errorWithEmptyDetails.getDetails());
        assertTrue(errorWithEmptyDetails.getDetails().isEmpty());
    }

    @Test
    void testErrorResponseDifferentStatusCodes() {
        ErrorResponse badRequest = ErrorResponse.builder()
                .timestamp(timestamp)
                .status(400)
                .error("Bad Request")
                .message("Invalid input")
                .path("/api/bad")
                .build();

        ErrorResponse notFound = ErrorResponse.builder()
                .timestamp(timestamp)
                .status(404)
                .error("Not Found")
                .message("Resource not found")
                .path("/api/notfound")
                .build();

        ErrorResponse serverError = ErrorResponse.builder()
                .timestamp(timestamp)
                .status(500)
                .error("Internal Server Error")
                .message("Server error")
                .path("/api/error")
                .build();

        assertEquals(400, badRequest.getStatus());
        assertEquals(404, notFound.getStatus());
        assertEquals(500, serverError.getStatus());
    }

    @Test
    void testErrorResponseToString() {
        String toString = errorResponse.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("ErrorResponse"));
    }

    @Test
    void testErrorResponseImmutability() {
        assertNotNull(errorResponse.getTimestamp());
        assertNotNull(errorResponse.getStatus());
        assertNotNull(errorResponse.getError());
        assertNotNull(errorResponse.getMessage());
        assertNotNull(errorResponse.getPath());
    }

    @Test
    void testErrorResponseWithNullMessage() {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .message(null)
                .timestamp(LocalDateTime.now())
                .build();
        
        assertNull(errorResponse.getMessage());
        assertNotNull(errorResponse.getTimestamp());
    }

    @Test
    void testErrorResponseWithEmptyMessage() {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .message("")
                .timestamp(LocalDateTime.now())
                .build();
        
        assertEquals("", errorResponse.getMessage());
        assertNotNull(errorResponse.getTimestamp());
    }
}
