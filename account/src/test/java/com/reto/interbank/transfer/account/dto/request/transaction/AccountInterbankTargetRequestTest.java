package com.reto.interbank.transfer.account.dto.request.transaction;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class AccountInterbankTargetRequestTest {

    private Validator validator;
    private AccountInterbankTargetRequest accountRequest;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
        
        accountRequest = new AccountInterbankTargetRequest();
    }

    @Test
    @DisplayName("Valid account request with 14 digits should pass validation")
    void validAccountRequestWith14DigitsShouldPassValidation() {
        accountRequest.setNumber("12345678901234");

        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).isEmpty();
    }

    @Test
    @DisplayName("Valid account request with 20 digits should pass validation")
    void validAccountRequestWith20DigitsShouldPassValidation() {
        accountRequest.setNumber("00112345678901234001");

        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).isEmpty();
    }

    @Test
    @DisplayName("Account request with blank number should fail validation")
    void accountRequestWithBlankNumberShouldFailValidation() {
        accountRequest.setNumber("");

        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).hasSize(2);
        assertThat(violations).extracting("message").contains("From account number is required", "The account number must have 14 or 20 digits");
    }

    @Test
    @DisplayName("Account request with null number should fail validation")
    void accountRequestWithNullNumberShouldFailValidation() {
        accountRequest.setNumber(null);

        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("From account number is required");
    }

    @Test
    @DisplayName("Account request with 13 digits should fail validation")
    void accountRequestWith13DigitsShouldFailValidation() {
        accountRequest.setNumber("1234567890123");

        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("The account number must have 14 or 20 digits");
    }

    @Test
    @DisplayName("Account request with 15 digits should fail validation")
    void accountRequestWith15DigitsShouldFailValidation() {
        accountRequest.setNumber("123456789012345");

        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("The account number must have 14 or 20 digits");
    }

    @Test
    @DisplayName("Account request with 19 digits should fail validation")
    void accountRequestWith19DigitsShouldFailValidation() {
        accountRequest.setNumber("0011234567890123400");

        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("The account number must have 14 or 20 digits");
    }

    @Test
    @DisplayName("Account request with 21 digits should fail validation")
    void accountRequestWith21DigitsShouldFailValidation() {
        accountRequest.setNumber("001123456789012340001");

        Set<ConstraintViolation<AccountInterbankTargetRequest>> violations = validator.validate(accountRequest);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("The account number must have 14 or 20 digits");
    }

    @Test
    @DisplayName("Getters and setters should work correctly")
    void gettersAndSettersShouldWorkCorrectly() {
        String number = "12345678901234";

        accountRequest.setNumber(number);

        assertThat(accountRequest.getNumber()).isEqualTo(number);
    }

    @Test
    @DisplayName("All args constructor should work correctly")
    void allArgsConstructorShouldWorkCorrectly() {
        String number = "98765432109876";

        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest(number);

        assertThat(request.getNumber()).isEqualTo(number);
    }

    @Test
    @DisplayName("No args constructor should work correctly")
    void noArgsConstructorShouldWorkCorrectly() {
        AccountInterbankTargetRequest request = new AccountInterbankTargetRequest();

        assertThat(request).isNotNull();
        assertThat(request.getNumber()).isNull();
    }
}
