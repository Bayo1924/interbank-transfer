package com.reto.interbank.transfer.account.controller.handler;

import com.reto.interbank.transfer.account.dto.response.ErrorResponse;
import com.reto.interbank.transfer.account.exception.AccountNotFoundException;
import com.reto.interbank.transfer.account.exception.InsufficientFoundsException;
import com.reto.interbank.transfer.account.exception.InvalidAmountException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import javax.validation.Path;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GlobalExceptionHandlerTest {

    @Mock
    private HttpServletRequest httpServletRequest;

    @InjectMocks
    private GlobalExceptionHandler globalExceptionHandler;

    @BeforeEach
    void setUp() {
        when(httpServletRequest.getRequestURI()).thenReturn("/api/v1/account");
    }

    @Test
    @DisplayName("Handle account not found should return 404")
    void handleAccountNotFoundShouldReturn404() {
        AccountNotFoundException exception = new AccountNotFoundException("Account not found");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleAccountNotFound(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody().getError()).isEqualTo("Account not found");
        assertThat(response.getBody().getMessage()).isEqualTo("Account not found");
        assertThat(response.getBody().getStatus()).isEqualTo(404);
    }

    @Test
    @DisplayName("Handle insufficient funds should return 422")
    void handleInsufficientFundsShouldReturn422() {
        InsufficientFoundsException exception = new InsufficientFoundsException("Insufficient balance");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleInsufficientFunds(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNPROCESSABLE_ENTITY);
        assertThat(response.getBody().getError()).isEqualTo("Insufficient funds");
        assertThat(response.getBody().getMessage()).isEqualTo("Insufficient balance");
        assertThat(response.getBody().getStatus()).isEqualTo(422);
    }

    @Test
    @DisplayName("Handle validation exception should return 400")
    void handleValidationShouldReturn400() {
        BindingResult bindingResult = mock(BindingResult.class);
        when(bindingResult.getAllErrors()).thenReturn(Collections.emptyList());
        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleValidation(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().getError()).isEqualTo("Validation failed");
        assertThat(response.getBody().getMessage()).isEqualTo("Invalid request body");
        assertThat(response.getBody().getStatus()).isEqualTo(400);
    }

    @Test
    @DisplayName("Handle constraint violation should return 400")
    void handleConstraintViolationShouldReturn400() {
        ConstraintViolationException exception = new ConstraintViolationException(Collections.emptySet());

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleConstraintViolation(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().getError()).isEqualTo("Constraint violation");
        assertThat(response.getBody().getMessage()).isEqualTo("Invalid request parameters");
        assertThat(response.getBody().getStatus()).isEqualTo(400);
    }

    @Test
    @DisplayName("Handle not readable exception should return 400")
    void handleNotReadableShouldReturn400() {
        HttpMessageNotReadableException exception = new HttpMessageNotReadableException("Malformed JSON", new RuntimeException());

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleNotReadable(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().getError()).isEqualTo("Malformed JSON");
        assertThat(response.getBody().getMessage()).isEqualTo("Request body could not be parsed");
        assertThat(response.getBody().getStatus()).isEqualTo(400);
    }

    @Test
    @DisplayName("Handle missing parameter should return 400")
    void handleMissingParamShouldReturn400() {
        MissingServletRequestParameterException exception = new MissingServletRequestParameterException("accountNumber", "String");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleMissingParam(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().getError()).isEqualTo("Missing parameter");
        assertThat(response.getBody().getMessage()).isEqualTo("accountNumber is required");
        assertThat(response.getBody().getStatus()).isEqualTo(400);
    }

    @Test
    @DisplayName("Handle method not supported should return 405")
    void handleMethodNotSupportedShouldReturn405() {
        HttpRequestMethodNotSupportedException exception = new HttpRequestMethodNotSupportedException("POST", new String[]{"GET"});

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleMethodNotSupported(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.METHOD_NOT_ALLOWED);
        assertThat(response.getBody().getError()).isEqualTo("Method not allowed");
        assertThat(response.getBody().getStatus()).isEqualTo(405);
    }

    @Test
    @DisplayName("Handle illegal argument should return 400")
    void handleIllegalArgumentShouldReturn400() {
        IllegalArgumentException exception = new IllegalArgumentException("Invalid argument");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleIllegalArgument(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().getError()).isEqualTo("Illegal argument");
        assertThat(response.getBody().getMessage()).isEqualTo("Invalid argument");
        assertThat(response.getBody().getStatus()).isEqualTo(400);
    }

    @Test
    @DisplayName("Handle generic exception should return 500")
    void handleGenericShouldReturn500() {
        RuntimeException exception = new RuntimeException("Unexpected error");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleGeneric(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(response.getBody().getError()).isEqualTo("Internal error");
        assertThat(response.getBody().getMessage()).isEqualTo("Unexpected error occurred");
        assertThat(response.getBody().getStatus()).isEqualTo(500);
        assertThat(response.getBody().getDetails()).contains("RuntimeException");
    }

    @Test
    @DisplayName("Handle validation exception with field errors should return 400")
    void handleValidationWithFieldErrorsShouldReturn400() {
        BindingResult bindingResult = mock(BindingResult.class);
        FieldError fieldError = new FieldError("accountRequest", "name", "Name is required");
        when(bindingResult.getAllErrors()).thenReturn(Collections.singletonList(fieldError));
        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleValidation(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().getError()).isEqualTo("Validation failed");
        assertThat(response.getBody().getMessage()).isEqualTo("Invalid request body");
        assertThat(response.getBody().getStatus()).isEqualTo(400);
        assertThat(response.getBody().getDetails()).contains("name: Name is required");
    }

    @Test
    @DisplayName("Handle validation exception with object errors should return 400")
    void handleValidationWithObjectErrorsShouldReturn400() {
        BindingResult bindingResult = mock(BindingResult.class);
        ObjectError objectError = new ObjectError("accountRequest", "Invalid account data");
        when(bindingResult.getAllErrors()).thenReturn(Collections.singletonList(objectError));
        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleValidation(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().getError()).isEqualTo("Validation failed");
        assertThat(response.getBody().getMessage()).isEqualTo("Invalid request body");
        assertThat(response.getBody().getStatus()).isEqualTo(400);
        assertThat(response.getBody().getDetails()).contains("Invalid account data");
    }

    @Test
    @DisplayName("Handle constraint violation with multiple violations should return 400")
    void handleConstraintViolationWithMultipleViolationsShouldReturn400() {
        Set<ConstraintViolation<?>> violations = new HashSet<>();
        ConstraintViolation<?> violation1 = mock(ConstraintViolation.class);
        ConstraintViolation<?> violation2 = mock(ConstraintViolation.class);
        
        when(violation1.getPropertyPath()).thenReturn(mock(Path.class));
        when(violation1.getMessage()).thenReturn("Name is required");
        when(violation1.getPropertyPath().toString()).thenReturn("name");
        
        when(violation2.getPropertyPath()).thenReturn(mock(Path.class));
        when(violation2.getMessage()).thenReturn("Balance must be positive");
        when(violation2.getPropertyPath().toString()).thenReturn("balance");
        
        violations.add(violation1);
        violations.add(violation2);
        
        ConstraintViolationException exception = new ConstraintViolationException("Validation failed", violations);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleConstraintViolation(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().getError()).isEqualTo("Constraint violation");
        assertThat(response.getBody().getMessage()).isEqualTo("Invalid request parameters");
        assertThat(response.getBody().getStatus()).isEqualTo(400);
        assertThat(response.getBody().getDetails()).hasSize(2);
    }

    @Test
    @DisplayName("Handle invalid amount should return 400")
    void handleInvalidAmountShouldReturn400() {
        InvalidAmountException exception = new InvalidAmountException("Transfer amount must be greater than zero");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleInvalidAmount(exception, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().getError()).isEqualTo("Invalid amount");
        assertThat(response.getBody().getMessage()).isEqualTo("Transfer amount must be greater than zero");
        assertThat(response.getBody().getStatus()).isEqualTo(400);
    }
}
