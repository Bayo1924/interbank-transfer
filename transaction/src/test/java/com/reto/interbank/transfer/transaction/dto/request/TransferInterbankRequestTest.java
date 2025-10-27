package com.reto.interbank.transfer.transaction.dto.request;

import com.reto.interbank.transfer.transaction.model.CurrencyType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import java.math.BigDecimal;
import java.util.Set;

class TransferInterbankRequestTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void testTransferInterbankRequestBuilder() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest("98765432109876");
        
        TransferInterbankRequest request = new TransferInterbankRequest(
                accountFrom,
                accountTo,
                new BigDecimal("100.50"),
                CurrencyType.USD
        );

        assertNotNull(request);
        assertEquals(accountFrom, request.getAccountFrom());
        assertEquals(accountTo, request.getAccountTo());
        assertEquals(new BigDecimal("100.50"), request.getAmount());
        assertEquals(CurrencyType.USD, request.getCurrencyType());
    }

    @Test
    void testTransferInterbankRequestAllArgsConstructor() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest("98765432109876");
        
        TransferInterbankRequest request = new TransferInterbankRequest(
                accountFrom,
                accountTo,
                new BigDecimal("200.75"),
                CurrencyType.PEN
        );

        assertEquals(accountFrom, request.getAccountFrom());
        assertEquals(accountTo, request.getAccountTo());
        assertEquals(new BigDecimal("200.75"), request.getAmount());
        assertEquals(CurrencyType.PEN, request.getCurrencyType());
    }

    @Test
    void testTransferInterbankRequestNoArgsConstructor() {
        TransferInterbankRequest request = new TransferInterbankRequest();
        assertNotNull(request);
    }

    @Test
    void testTransferInterbankRequestSetters() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest("11111111111111");
        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest("22222222222222");
        
        TransferInterbankRequest request = new TransferInterbankRequest();
        request.setAccountFrom(accountFrom);
        request.setAccountTo(accountTo);
        request.setAmount(new BigDecimal("300.00"));
        request.setCurrencyType(CurrencyType.USD);

        assertEquals(accountFrom, request.getAccountFrom());
        assertEquals(accountTo, request.getAccountTo());
        assertEquals(new BigDecimal("300.00"), request.getAmount());
        assertEquals(CurrencyType.USD, request.getCurrencyType());
    }

    @Test
    void testTransferInterbankRequestValidRequest() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest("98765432109876");
        
        TransferInterbankRequest request = new TransferInterbankRequest(
                accountFrom,
                accountTo,
                new BigDecimal("100.00"),
                CurrencyType.USD
        );

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(request);
        assertTrue(violations.isEmpty());
    }

    @Test
    void testTransferInterbankRequestNullAccountFrom() {
        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest("98765432109876");
        
        TransferInterbankRequest request = new TransferInterbankRequest(
                null,
                accountTo,
                new BigDecimal("100.00"),
                CurrencyType.USD
        );

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("required")));
    }

    @Test
    void testTransferInterbankRequestNullAccountTo() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest("12345678901234");
        
        TransferInterbankRequest request = new TransferInterbankRequest(
                accountFrom,
                null,
                new BigDecimal("100.00"),
                CurrencyType.USD
        );

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("required")));
    }

    @Test
    void testTransferInterbankRequestNullAmount() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest("98765432109876");
        
        TransferInterbankRequest request = new TransferInterbankRequest(
                accountFrom,
                accountTo,
                null,
                CurrencyType.USD
        );

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("required")));
    }

    @Test
    void testTransferInterbankRequestNullCurrencyType() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest("98765432109876");
        
        TransferInterbankRequest request = new TransferInterbankRequest(
                accountFrom,
                accountTo,
                new BigDecimal("100.00"),
                null
        );

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("required")));
    }

    @Test
    void testTransferInterbankRequestInvalidAmountTooSmall() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest("98765432109876");
        
        TransferInterbankRequest request = new TransferInterbankRequest(
                accountFrom,
                accountTo,
                new BigDecimal("0.00"),
                CurrencyType.USD
        );

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("0.01")));
    }

    @Test
    void testTransferInterbankRequestInvalidAmountNegative() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest("98765432109876");
        
        TransferInterbankRequest request = new TransferInterbankRequest(
                accountFrom,
                accountTo,
                new BigDecimal("-10.00"),
                CurrencyType.USD
        );

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("0.01")));
    }

    @Test
    void testTransferInterbankRequestValidMinimumAmount() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest("98765432109876");
        
        TransferInterbankRequest request = new TransferInterbankRequest(
                accountFrom,
                accountTo,
                new BigDecimal("0.01"),
                CurrencyType.USD
        );

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(request);
        assertTrue(violations.isEmpty());
    }

    @Test
    void testTransferInterbankRequestWithDifferentCurrencies() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest("98765432109876");
        
        TransferInterbankRequest usdRequest = new TransferInterbankRequest(
                accountFrom,
                accountTo,
                new BigDecimal("100.00"),
                CurrencyType.USD
        );

        TransferInterbankRequest penRequest = new TransferInterbankRequest(
                accountFrom,
                accountTo,
                new BigDecimal("100.00"),
                CurrencyType.PEN
        );

        assertEquals(CurrencyType.USD, usdRequest.getCurrencyType());
        assertEquals(CurrencyType.PEN, penRequest.getCurrencyType());
        assertNotEquals(usdRequest.getCurrencyType(), penRequest.getCurrencyType());
    }

    @Test
    void testTransferInterbankRequestEqualsAndHashCode() {
        AccountInterbankTargetRequest accountFrom1 = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest accountTo1 = new AccountInterbankTargetRequest("98765432109876");
        AccountInterbankTargetRequest accountFrom2 = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest accountTo2 = new AccountInterbankTargetRequest("98765432109876");
        
        TransferInterbankRequest request1 = new TransferInterbankRequest(
                accountFrom1,
                accountTo1,
                new BigDecimal("100.00"),
                CurrencyType.USD
        );

        TransferInterbankRequest request2 = new TransferInterbankRequest(
                accountFrom2,
                accountTo2,
                new BigDecimal("100.00"),
                CurrencyType.USD
        );

        assertNotEquals(request1, request2);
        assertNotEquals(request1.hashCode(), request2.hashCode());
    }

    @Test
    void testTransferInterbankRequestToString() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest("12345678901234");
        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest("98765432109876");
        
        TransferInterbankRequest request = new TransferInterbankRequest(
                accountFrom,
                accountTo,
                new BigDecimal("100.00"),
                CurrencyType.USD
        );

        String toString = request.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("TransferInterbankRequest"));
    }
}
