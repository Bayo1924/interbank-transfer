package com.reto.interbank.transfer.account.model;

import com.reto.interbank.transfer.account.exception.InsufficientFoundsException;
import com.reto.interbank.transfer.account.exception.InvalidAmountException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.time.LocalDateTime;

class AccountTest {

    @Test
    @DisplayName("Debit should subtract from balance")
    void debit_subtractsFromBalance() {
        Account acc = Account.builder()
                .balance(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .build();

        acc.debit(new BigDecimal("10.00"));

        assertThat(acc.getBalance()).isEqualByComparingTo("90.00");
    }

    @Test
    @DisplayName("Credit should add to balance")
    void credit_addsToBalance() {
        Account acc = Account.builder()
                .balance(new BigDecimal("90.00"))
                .currency(CurrencyType.USD)
                .build();

        acc.credit(new BigDecimal("5.00"));

        assertThat(acc.getBalance()).isEqualByComparingTo("95.00");
    }

    @Test
    @DisplayName("Debit with insufficient funds should throw exception")
    void debit_withInsufficientFunds_shouldThrowException() {
        Account acc = Account.builder()
                .balance(new BigDecimal("50.00"))
                .currency(CurrencyType.USD)
                .build();

        assertThatThrownBy(() -> acc.debit(new BigDecimal("100.00")))
                .isInstanceOf(InsufficientFoundsException.class)
                .hasMessage("Insufficient balance");
    }

    @Test
    @DisplayName("Debit with exact balance should throw exception")
    void debit_withExactBalance_shouldThrowException() {
        Account acc = Account.builder()
                .balance(new BigDecimal("50.00"))
                .currency(CurrencyType.USD)
                .build();

        assertThatThrownBy(() -> acc.debit(new BigDecimal("50.00")))
                .isInstanceOf(InsufficientFoundsException.class)
                .hasMessage("Insufficient balance");
    }

    @Test
    @DisplayName("Builder should create account correctly")
    void builder_shouldCreateAccountCorrectly() {
        String id = "123e4567-e89b-12d3-a456-426614174000";
        String name = "John Doe";
        BigDecimal balance = new BigDecimal("1000.00");
        CurrencyType currency = CurrencyType.USD;
        String number = "12345678901234";
        String externalNumber = "00112345678901234001";
        LocalDateTime createdAt = LocalDateTime.now();
        LocalDateTime updatedAt = LocalDateTime.now();

        Account account = Account.builder()
                .id(id)
                .name(name)
                .balance(balance)
                .currency(currency)
                .number(number)
                .externalNumber(externalNumber)
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .build();

        assertThat(account.getId()).isEqualTo(id);
        assertThat(account.getName()).isEqualTo(name);
        assertThat(account.getBalance()).isEqualTo(balance);
        assertThat(account.getCurrency()).isEqualTo(currency);
        assertThat(account.getNumber()).isEqualTo(number);
        assertThat(account.getExternalNumber()).isEqualTo(externalNumber);
        assertThat(account.getCreatedAt()).isEqualTo(createdAt);
        assertThat(account.getUpdatedAt()).isEqualTo(updatedAt);
    }

    @Test
    @DisplayName("All args constructor should work correctly")
    void allArgsConstructor_shouldWorkCorrectly() {
        String id = "123e4567-e89b-12d3-a456-426614174000";
        String name = "Jane Doe";
        BigDecimal balance = new BigDecimal("500.00");
        CurrencyType currency = CurrencyType.PEN;
        String number = "98765432109876";
        String externalNumber = "00298765432109876002";
        LocalDateTime createdAt = LocalDateTime.now();
        LocalDateTime updatedAt = LocalDateTime.now();

        Account account = new Account(id, name, balance, currency, number, externalNumber, createdAt, updatedAt);

        assertThat(account.getId()).isEqualTo(id);
        assertThat(account.getName()).isEqualTo(name);
        assertThat(account.getBalance()).isEqualTo(balance);
        assertThat(account.getCurrency()).isEqualTo(currency);
        assertThat(account.getNumber()).isEqualTo(number);
        assertThat(account.getExternalNumber()).isEqualTo(externalNumber);
        assertThat(account.getCreatedAt()).isEqualTo(createdAt);
        assertThat(account.getUpdatedAt()).isEqualTo(updatedAt);
    }

    @Test
    @DisplayName("No args constructor should work correctly")
    void noArgsConstructor_shouldWorkCorrectly() {
        Account account = new Account();

        assertThat(account).isNotNull();
    }

    @Test
    @DisplayName("Setters should work correctly")
    void setters_shouldWorkCorrectly() {
        Account account = new Account();
        String id = "123e4567-e89b-12d3-a456-426614174000";
        String name = "Test User";
        BigDecimal balance = new BigDecimal("750.00");
        CurrencyType currency = CurrencyType.USD;
        String number = "11111111111111";
        String externalNumber = "00111111111111111001";
        LocalDateTime createdAt = LocalDateTime.now();
        LocalDateTime updatedAt = LocalDateTime.now();

        account.setId(id);
        account.setName(name);
        account.setBalance(balance);
        account.setCurrency(currency);
        account.setNumber(number);
        account.setExternalNumber(externalNumber);
        account.setCreatedAt(createdAt);
        account.setUpdatedAt(updatedAt);

        assertThat(account.getId()).isEqualTo(id);
        assertThat(account.getName()).isEqualTo(name);
        assertThat(account.getBalance()).isEqualTo(balance);
        assertThat(account.getCurrency()).isEqualTo(currency);
        assertThat(account.getNumber()).isEqualTo(number);
        assertThat(account.getExternalNumber()).isEqualTo(externalNumber);
        assertThat(account.getCreatedAt()).isEqualTo(createdAt);
        assertThat(account.getUpdatedAt()).isEqualTo(updatedAt);
    }

    @Test
    @DisplayName("Debit with null amount should throw InvalidAmountException")
    void debitWithNullAmountShouldThrowInvalidAmountException() {
        Account acc = Account.builder()
                .balance(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .build();

        assertThatThrownBy(() -> acc.debit(null))
                .isInstanceOf(InvalidAmountException.class)
                .hasMessage("Debit amount must be greater than zero");
    }

    @Test
    @DisplayName("Debit with zero amount should throw InvalidAmountException")
    void debitWithZeroAmountShouldThrowInvalidAmountException() {
        Account acc = Account.builder()
                .balance(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .build();

        assertThatThrownBy(() -> acc.debit(BigDecimal.ZERO))
                .isInstanceOf(InvalidAmountException.class)
                .hasMessage("Debit amount must be greater than zero");
    }

    @Test
    @DisplayName("Debit with negative amount should throw InvalidAmountException")
    void debitWithNegativeAmountShouldThrowInvalidAmountException() {
        Account acc = Account.builder()
                .balance(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .build();

        assertThatThrownBy(() -> acc.debit(new BigDecimal("-10.00")))
                .isInstanceOf(InvalidAmountException.class)
                .hasMessage("Debit amount must be greater than zero");
    }

    @Test
    @DisplayName("Credit with null amount should throw InvalidAmountException")
    void creditWithNullAmountShouldThrowInvalidAmountException() {
        Account acc = Account.builder()
                .balance(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .build();

        assertThatThrownBy(() -> acc.credit(null))
                .isInstanceOf(InvalidAmountException.class)
                .hasMessage("Credit amount must be greater than zero");
    }

    @Test
    @DisplayName("Credit with zero amount should throw InvalidAmountException")
    void credit_withZeroAmountShouldThrowInvalidAmountException() {
        Account acc = Account.builder()
                .balance(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .build();

        assertThatThrownBy(() -> acc.credit(BigDecimal.ZERO))
                .isInstanceOf(InvalidAmountException.class)
                .hasMessage("Credit amount must be greater than zero");
    }

    @Test
    @DisplayName("Credit with negative amount should throw InvalidAmountException")
    void creditWithNegativeAmountShouldThrowInvalidAmountException() {
        Account acc = Account.builder()
                .balance(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .build();

        assertThatThrownBy(() -> acc.credit(new BigDecimal("-10.00")))
                .isInstanceOf(InvalidAmountException.class)
                .hasMessage("Credit amount must be greater than zero");
    }
}
