package com.reto.interbank.transfer.transaction.exception;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.reto.interbank.transfer.transaction.dto.ErrorResponse;
import feign.FeignException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.nio.ByteBuffer;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler globalExceptionHandler;

    @Mock
    private HttpServletRequest httpServletRequest;

    @BeforeEach
    void setUp() {
        globalExceptionHandler = new GlobalExceptionHandler();
        when(httpServletRequest.getRequestURI()).thenReturn("/api/transfer");
    }

    @Test
    void testHandleFailedTransferException() {
        String message = "Transfer failed due to insufficient funds";
        FailedTransferException exception = new FailedTransferException(message);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleInsufficientFunds(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY.value(), errorResponse.getStatus());
        assertEquals("Failed transfer", errorResponse.getError());
        assertEquals(message, errorResponse.getMessage());
        assertEquals("/api/transfer", errorResponse.getPath());
        assertNotNull(errorResponse.getTimestamp());
    }

    @Test
    void testHandleTransactionNotFoundException() {
        String message = "Transaction not found";
        TransactionNotFoundException exception = new TransactionNotFoundException(message);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleInsufficientFunds(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY.value(), errorResponse.getStatus());
        assertEquals("Transaction not found", errorResponse.getError());
        assertEquals(message, errorResponse.getMessage());
        assertEquals("/api/transfer", errorResponse.getPath());
        assertNotNull(errorResponse.getTimestamp());
    }

    @Test
    void testHandleMethodArgumentNotValidException() {
        FieldError fieldError1 = new FieldError("object", "field1", "Field 1 is required");
        FieldError fieldError2 = new FieldError("object", "field2", "Field 2 is invalid");

        BindingResult bindingResult = new org.springframework.validation.BeanPropertyBindingResult(new Object(), "object");
        bindingResult.addError(fieldError1);
        bindingResult.addError(fieldError2);

        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleValidation(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.BAD_REQUEST.value(), errorResponse.getStatus());
        assertEquals("Validation failed", errorResponse.getError());
        assertEquals("Invalid request body", errorResponse.getMessage());
        assertEquals("/api/transfer", errorResponse.getPath());
        assertNotNull(errorResponse.getDetails());
        assertEquals(2, errorResponse.getDetails().size());
        assertTrue(errorResponse.getDetails().contains("field1: Field 1 is required"));
        assertTrue(errorResponse.getDetails().contains("field2: Field 2 is invalid"));
    }

    @Test
    void testHandleFeignExceptionWithMessage() throws Exception {
        String responseBody = "{\"message\":\"Account not found\"}";
        ByteBuffer buffer = ByteBuffer.wrap(responseBody.getBytes());
        FeignException exception = mock(FeignException.class);
        
        when(exception.responseBody()).thenReturn(java.util.Optional.of(buffer));

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleFeignException(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY.value(), errorResponse.getStatus());
        assertEquals("Account Service Error", errorResponse.getError());
        assertEquals("Account not found", errorResponse.getMessage());
        assertEquals("/api/transfer", errorResponse.getPath());
    }

    @Test
    void testHandleFeignExceptionWithError() throws Exception {
        String responseBody = "{\"error\":\"Service unavailable\"}";
        ByteBuffer buffer = ByteBuffer.wrap(responseBody.getBytes());
        FeignException exception = mock(FeignException.class);
        
        when(exception.responseBody()).thenReturn(java.util.Optional.of(buffer));

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleFeignException(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals("Service unavailable", errorResponse.getMessage());
    }

    @Test
    void testHandleFeignExceptionWithDetails() throws Exception {
        String responseBody = "{\"details\":[\"Detail 1\",\"Detail 2\"]}";
        ByteBuffer buffer = ByteBuffer.wrap(responseBody.getBytes());
        FeignException exception = mock(FeignException.class);
        
        when(exception.responseBody()).thenReturn(java.util.Optional.of(buffer));

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleFeignException(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals("Detail 1", errorResponse.getMessage());
    }

    @Test
    void testHandleFeignExceptionWithoutResponseBody() {
        FeignException exception = mock(FeignException.class);
        when(exception.responseBody()).thenReturn(java.util.Optional.empty());

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleFeignException(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals("Error from account service", errorResponse.getMessage());
    }

    @Test
    void testHandleConstraintViolationException() {
        ConstraintViolation<?> violation1 = mock(ConstraintViolation.class);
        ConstraintViolation<?> violation2 = mock(ConstraintViolation.class);
        
        when(violation1.getPropertyPath()).thenReturn(mock(javax.validation.Path.class));
        when(violation1.getMessage()).thenReturn("Field 1 is required");
        when(violation2.getPropertyPath()).thenReturn(mock(javax.validation.Path.class));
        when(violation2.getMessage()).thenReturn("Field 2 is invalid");
        
        when(violation1.getPropertyPath().toString()).thenReturn("field1");
        when(violation2.getPropertyPath().toString()).thenReturn("field2");
        
        Set<ConstraintViolation<?>> violations = Set.of(violation1, violation2);
        ConstraintViolationException exception = new ConstraintViolationException("Constraint violation", violations);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleConstraintViolation(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.BAD_REQUEST.value(), errorResponse.getStatus());
        assertEquals("Constraint violation", errorResponse.getError());
        assertEquals("Invalid request parameters", errorResponse.getMessage());
        assertNotNull(errorResponse.getDetails());
        assertEquals(2, errorResponse.getDetails().size());
    }

    @Test
    void testHandleHttpMessageNotReadableException() {
        HttpMessageNotReadableException exception = new HttpMessageNotReadableException("Malformed JSON");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleNotReadable(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.BAD_REQUEST.value(), errorResponse.getStatus());
        assertEquals("Malformed JSON", errorResponse.getError());
        assertEquals("Request body could not be parsed", errorResponse.getMessage());
    }

    @Test
    void testHandleMissingServletRequestParameterException() {
        MissingServletRequestParameterException exception = new MissingServletRequestParameterException("paramName", "String");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleMissingParam(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.BAD_REQUEST.value(), errorResponse.getStatus());
        assertEquals("Missing parameter", errorResponse.getError());
        assertEquals("paramName is required", errorResponse.getMessage());
    }

    @Test
    void testHandleHttpRequestMethodNotSupportedException() {
        HttpRequestMethodNotSupportedException exception = new HttpRequestMethodNotSupportedException("POST", new String[]{"GET"});

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleMethodNotSupported(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.METHOD_NOT_ALLOWED, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.METHOD_NOT_ALLOWED.value(), errorResponse.getStatus());
        assertEquals("Method not allowed", errorResponse.getError());
        assertNotNull(errorResponse.getMessage());
    }

    @Test
    void testHandleIllegalArgumentException() {
        String message = "Invalid argument provided";
        IllegalArgumentException exception = new IllegalArgumentException(message);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleIllegalArgument(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.BAD_REQUEST.value(), errorResponse.getStatus());
        assertEquals("Illegal argument", errorResponse.getError());
        assertEquals(message, errorResponse.getMessage());
    }

    @Test
    void testHandleGenericException() {
        String message = "Unexpected error";
        RuntimeException exception = new RuntimeException(message);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleGeneric(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), errorResponse.getStatus());
        assertEquals("Internal error", errorResponse.getError());
        assertEquals("Unexpected error occurred", errorResponse.getMessage());
        assertNotNull(errorResponse.getDetails());
        assertEquals(1, errorResponse.getDetails().size());
        assertEquals("RuntimeException", errorResponse.getDetails().get(0));
    }

    @Test
    void testBuildMethod() {
        String message = "Test error";
        FailedTransferException exception = new FailedTransferException(message);
        List<String> details = List.of("Detail 1", "Detail 2");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleInsufficientFunds(exception, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        
        ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertNotNull(errorResponse.getTimestamp());
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY.value(), errorResponse.getStatus());
        assertEquals("Failed transfer", errorResponse.getError());
        assertEquals(message, errorResponse.getMessage());
        assertEquals("/api/transfer", errorResponse.getPath());
    }

}
