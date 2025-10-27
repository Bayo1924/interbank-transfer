package com.reto.interbank.transfer.account.dto.response;

import com.reto.interbank.transfer.account.model.CurrencyType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class AccountResponseTest {

    @Test
    @DisplayName("Builder should create AccountResponse correctly")
    void builder_shouldCreateAccountResponseCorrectly() {
        String id = "123e4567-e89b-12d3-a456-426614174000";
        String name = "John Doe";
        BigDecimal balance = new BigDecimal("1000.00");
        String number = "12345678901234";
        String externalNumber = "00112345678901234001";
        CurrencyType currency = CurrencyType.USD;

        AccountResponse response = AccountResponse.builder()
                .id(id)
                .name(name)
                .balance(balance)
                .number(number)
                .externalNumber(externalNumber)
                .currency(currency)
                .build();

        assertThat(response.getId()).isEqualTo(id);
        assertThat(response.getName()).isEqualTo(name);
        assertThat(response.getBalance()).isEqualTo(balance);
        assertThat(response.getNumber()).isEqualTo(number);
        assertThat(response.getExternalNumber()).isEqualTo(externalNumber);
        assertThat(response.getCurrency()).isEqualTo(currency);
    }

    @Test
    @DisplayName("All args constructor should work correctly")
    void allArgsConstructor_shouldWorkCorrectly() {
        String id = "123e4567-e89b-12d3-a456-426614174000";
        String name = "Jane Doe";
        BigDecimal balance = new BigDecimal("500.00");
        String number = "98765432109876";
        String externalNumber = "00298765432109876002";
        CurrencyType currency = CurrencyType.PEN;

        AccountResponse response = new AccountResponse(id, name, balance, number, externalNumber, currency);

        assertThat(response.getId()).isEqualTo(id);
        assertThat(response.getName()).isEqualTo(name);
        assertThat(response.getBalance()).isEqualTo(balance);
        assertThat(response.getNumber()).isEqualTo(number);
        assertThat(response.getExternalNumber()).isEqualTo(externalNumber);
        assertThat(response.getCurrency()).isEqualTo(currency);
    }

}
