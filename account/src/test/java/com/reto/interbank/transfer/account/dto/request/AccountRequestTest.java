package com.reto.interbank.transfer.account.dto.request;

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

class AccountRequestTest {

    private Validator validator;
    private AccountRequest accountRequest;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
        
        accountRequest = new AccountRequest();
    }

    @Test
    @DisplayName("Valid account request should pass validation")
    void validAccountRequestShouldPassValidation() {
        accountRequest.setName("John Doe");
        accountRequest.setBalance(new BigDecimal("1000.00"));
        accountRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<AccountRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).isEmpty();
    }

    @Test
    @DisplayName("Account request with null name should fail validation")
    void accountRequestWithNullNameShouldFailValidation() {
        accountRequest.setName(null);
        accountRequest.setBalance(new BigDecimal("1000.00"));
        accountRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<AccountRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Name is required");
    }

    @Test
    @DisplayName("Account request with null balance should fail validation")
    void accountRequestWithNullBalanceShouldFailValidation() {
        accountRequest.setName("John Doe");
        accountRequest.setBalance(null);
        accountRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<AccountRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Balance is required");
    }

    @Test
    @DisplayName("Account request with negative balance should fail validation")
    void accountRequestWithNegativeBalanceShouldFailValidation() {
        accountRequest.setName("John Doe");
        accountRequest.setBalance(new BigDecimal("-100.00"));
        accountRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<AccountRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Balance must be zero or positive");
    }

    @Test
    @DisplayName("Account request with null currency type should fail validation")
    void accountRequestWithNullCurrencyTypeShouldFailValidation() {
        accountRequest.setName("John Doe");
        accountRequest.setBalance(new BigDecimal("1000.00"));
        accountRequest.setCurrencyType(null);

        Set<ConstraintViolation<AccountRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Currency type is required");
    }

    @Test
    @DisplayName("Account request with zero balance should pass validation")
    void accountRequestWithZeroBalanceShouldPassValidation() {
        accountRequest.setName("John Doe");
        accountRequest.setBalance(BigDecimal.ZERO);
        accountRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<AccountRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).isEmpty();
    }

    @Test
    @DisplayName("Getters and setters should work correctly")
    void gettersAndSettersShouldWorkCorrectly() {
        String name = "John Doe";
        BigDecimal balance = new BigDecimal("1000.00");
        CurrencyType currencyType = CurrencyType.PEN;

        accountRequest.setName(name);
        accountRequest.setBalance(balance);
        accountRequest.setCurrencyType(currencyType);

        assertThat(accountRequest.getName()).isEqualTo(name);
        assertThat(accountRequest.getBalance()).isEqualTo(balance);
        assertThat(accountRequest.getCurrencyType()).isEqualTo(currencyType);
    }

    @Test
    @DisplayName("All args constructor should work correctly")
    void allArgsConstructorShouldWorkCorrectly() {
        String name = "Jane Doe";
        BigDecimal balance = new BigDecimal("500.00");
        CurrencyType currencyType = CurrencyType.USD;

        AccountRequest request = new AccountRequest(name, balance, currencyType);

        assertThat(request.getName()).isEqualTo(name);
        assertThat(request.getBalance()).isEqualTo(balance);
        assertThat(request.getCurrencyType()).isEqualTo(currencyType);
    }

    @Test
    @DisplayName("No args constructor should work correctly")
    void noArgsConstructorShouldWorkCorrectly() {
        AccountRequest request = new AccountRequest();

        assertThat(request).isNotNull();
        assertThat(request.getName()).isNull();
        assertThat(request.getBalance()).isNull();
        assertThat(request.getCurrencyType()).isNull();
    }

    @Test
    @DisplayName("Account request with very large balance should pass validation")
    void accountRequestWithVeryLargeBalanceShouldPassValidation() {
        accountRequest.setName("John Doe");
        accountRequest.setBalance(new BigDecimal("999999999.99"));
        accountRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<AccountRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).isEmpty();
    }

    @Test
    @DisplayName("Account request with very small positive balance should pass validation")
    void accountRequestWithVerySmallPositiveBalanceShouldPassValidation() {
        accountRequest.setName("John Doe");
        accountRequest.setBalance(new BigDecimal("0.01"));
        accountRequest.setCurrencyType(CurrencyType.USD);

        Set<ConstraintViolation<AccountRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).isEmpty();
    }
}
