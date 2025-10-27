package com.reto.interbank.transfer.account.dto.request.transaction;

import com.reto.interbank.transfer.account.model.CurrencyType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import java.math.BigDecimal;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class TransferInterbankRequestTest {

    private Validator validator;
    private TransferInterbankRequest transferRequest;
    private AccountInterbankTargetRequest accountFrom;
    private AccountInterbankTargetRequest accountTo;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
        
        transferRequest = new TransferInterbankRequest();
        
        accountFrom = new AccountInterbankTargetRequest();
        accountFrom.setNumber("12345678901234");
        
        accountTo = new AccountInterbankTargetRequest();
        accountTo.setNumber("0019876543210987001");
    }

    @Test
    @DisplayName("Valid transfer request should pass validation")
    void validTransferRequestShouldPassValidation() {
        transferRequest.setAccountFrom(accountFrom);
        transferRequest.setAccountTo(accountTo);
        transferRequest.setAmount(new BigDecimal("100.00"));
        transferRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(transferRequest);

        assertThat(violations).isEmpty();
    }

    @Test
    @DisplayName("Transfer request with null accountFrom should fail validation")
    void transferRequestWithNullAccountFromShouldFailValidation() {
        transferRequest.setAccountFrom(null);
        transferRequest.setAccountTo(accountTo);
        transferRequest.setAmount(new BigDecimal("100.00"));
        transferRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(transferRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Name is required");
    }

    @Test
    @DisplayName("Transfer request with null accountTo should fail validation")
    void transferRequestWithNullAccountToShouldFailValidation() {
        transferRequest.setAccountFrom(accountFrom);
        transferRequest.setAccountTo(null);
        transferRequest.setAmount(new BigDecimal("100.00"));
        transferRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(transferRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Name is required");
    }

    @Test
    @DisplayName("Transfer request with null amount should fail validation")
    void transferRequestWithNullAmountShouldFailValidation() {
        transferRequest.setAccountFrom(accountFrom);
        transferRequest.setAccountTo(accountTo);
        transferRequest.setAmount(null);
        transferRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(transferRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Amount is required");
    }

    @Test
    @DisplayName("Transfer request with negative amount should fail validation")
    void transferRequestWithNegativeAmountShouldFailValidation() {
        transferRequest.setAccountFrom(accountFrom);
        transferRequest.setAccountTo(accountTo);
        transferRequest.setAmount(new BigDecimal("-100.00"));
        transferRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(transferRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Transfer amount must be at least $0.01");
    }

    @Test
    @DisplayName("Transfer request with null currency type should fail validation")
    void transferRequestWithNullCurrencyTypeShouldFailValidation() {
        transferRequest.setAccountFrom(accountFrom);
        transferRequest.setAccountTo(accountTo);
        transferRequest.setAmount(new BigDecimal("100.00"));
        transferRequest.setCurrencyType(null);

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(transferRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("CurrencyType is required");
    }

    @Test
    @DisplayName("Transfer request with zero amount should fail validation")
    void transferRequestWithZeroAmountShouldFailValidation() {
        transferRequest.setAccountFrom(accountFrom);
        transferRequest.setAccountTo(accountTo);
        transferRequest.setAmount(BigDecimal.ZERO);
        transferRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(transferRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Transfer amount must be at least $0.01");
    }

    @Test
    @DisplayName("Getters and setters should work correctly")
    void gettersAndSettersShouldWorkCorrectly() {
        BigDecimal amount = new BigDecimal("100.00");
        CurrencyType currencyType = CurrencyType.PEN;

        transferRequest.setAccountFrom(accountFrom);
        transferRequest.setAccountTo(accountTo);
        transferRequest.setAmount(amount);
        transferRequest.setCurrencyType(currencyType);

        assertThat(transferRequest.getAccountFrom()).isEqualTo(accountFrom);
        assertThat(transferRequest.getAccountTo()).isEqualTo(accountTo);
        assertThat(transferRequest.getAmount()).isEqualTo(amount);
        assertThat(transferRequest.getCurrencyType()).isEqualTo(currencyType);
    }

    @Test
    @DisplayName("All args constructor should work correctly")
    void allArgsConstructorShouldWorkCorrectly() {
        BigDecimal amount = new BigDecimal("250.00");
        CurrencyType currencyType = CurrencyType.PEN;

        TransferInterbankRequest request = new TransferInterbankRequest(accountFrom, accountTo, amount, currencyType);

        assertThat(request.getAccountFrom()).isEqualTo(accountFrom);
        assertThat(request.getAccountTo()).isEqualTo(accountTo);
        assertThat(request.getAmount()).isEqualTo(amount);
        assertThat(request.getCurrencyType()).isEqualTo(currencyType);
    }

    @Test
    @DisplayName("No args constructor should work correctly")
    void noArgsConstructorShouldWorkCorrectly() {
        TransferInterbankRequest request = new TransferInterbankRequest();

        assertThat(request).isNotNull();
        assertThat(request.getAccountFrom()).isNull();
        assertThat(request.getAccountTo()).isNull();
        assertThat(request.getAmount()).isNull();
        assertThat(request.getCurrencyType()).isNull();
    }

    @Test
    @DisplayName("Transfer request with very large amount should pass validation")
    void transferRequestWithVeryLargeAmountShouldPassValidation() {
        transferRequest.setAccountFrom(accountFrom);
        transferRequest.setAccountTo(accountTo);
        transferRequest.setAmount(new BigDecimal("999999999.99"));
        transferRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(transferRequest);

        assertThat(violations).isEmpty();
    }

    @Test
    @DisplayName("Transfer request with very small amount should pass validation")
    void transferRequestWithVerySmallAmountShouldPassValidation() {
        transferRequest.setAccountFrom(accountFrom);
        transferRequest.setAccountTo(accountTo);
        transferRequest.setAmount(new BigDecimal("0.01"));
        transferRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<TransferInterbankRequest>> violations = validator.validate(transferRequest);

        assertThat(violations).isEmpty();
    }
}
