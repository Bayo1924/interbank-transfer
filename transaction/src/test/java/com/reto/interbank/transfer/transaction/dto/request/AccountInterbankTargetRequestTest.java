package com.reto.interbank.transfer.transaction.dto.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import java.util.Set;

class AccountInterbankTargetRequestTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void testAccountInterbankTargetRequestBuilder() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest("12345678901234");

        assertNotNull(request);
        assertEquals("12345678901234", request.getNumber());
    }

    @Test
    void testAccountInterbankTargetRequestAllArgsConstructor() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest("98765432109876");
        assertEquals("98765432109876", request.getNumber());
    }

    @Test
    void testAccountInterbankTargetRequestNoArgsConstructor() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest();
        assertNotNull(request);
    }

    @Test
    void testAccountInterbankTargetRequestSetters() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest();
        request.setNumber("11111111111111");
        assertEquals("11111111111111", request.getNumber());
    }

    @Test
    void testAccountInterbankTargetRequestValidNumber14Digits() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest("12345678901234");
        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(request);
        assertTrue(violations.isEmpty());
    }

    @Test
    void testAccountInterbankTargetRequestValidNumber20Digits() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest("12345678901234567890");
        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(request);
        assertTrue(violations.isEmpty());
    }

    @Test
    void testAccountInterbankTargetRequestInvalidNumberTooShort() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest("123456789");
        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("14 or 20 digits")));
    }

    @Test
    void testAccountInterbankTargetRequestInvalidNumberTooLong() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest("123456789012345678901");
        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("14 or 20 digits")));
    }

    @Test
    void testAccountInterbankTargetRequestInvalidNumberWrongLength() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest("123456789012345");
        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("14 or 20 digits")));
    }

    @Test
    void testAccountInterbankTargetRequestBlankNumber() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest("");
        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("required")));
    }

    @Test
    void testAccountInterbankTargetRequestNullNumber() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest();
        request.setNumber(null);
        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("required")));
    }

    @Test
    void testAccountInterbankTargetRequestEqualsAndHashCode() {
        AccountInterbankTargetRequest request1 = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest request2 = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest request3 = new AccountInterbankTargetRequest("98765432109876");

        assertNotEquals(request1, request2);
        assertNotEquals(request1.hashCode(), request2.hashCode());
        assertNotEquals(request1, request3);
        assertNotEquals(request1.hashCode(), request3.hashCode());
    }

    @Test
    void testAccountInterbankTargetRequestToString() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest("12345678901234");
        String toString = request.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("AccountInterbankTargetRequest"));
    }
}
