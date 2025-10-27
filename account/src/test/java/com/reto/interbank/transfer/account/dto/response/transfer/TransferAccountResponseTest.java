package com.reto.interbank.transfer.account.dto.response.transfer;

import com.reto.interbank.transfer.account.model.CurrencyType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TransferAccountResponseTest {

    @Test
    @DisplayName("Builder should create TransferAccountResponse correctly")
    void builder_shouldCreateTransferAccountResponseCorrectly() {
        String name = "John Doe";
        String number = "12345678901234";
        String externalNumber = "00112345678901234001";
        CurrencyType currency = CurrencyType.USD;

        TransferAccountResponse response = TransferAccountResponse.builder()
                .name(name)
                .number(number)
                .externalNumber(externalNumber)
                .currency(currency)
                .build();

        assertThat(response.getName()).isEqualTo(name);
        assertThat(response.getNumber()).isEqualTo(number);
        assertThat(response.getExternalNumber()).isEqualTo(externalNumber);
        assertThat(response.getCurrency()).isEqualTo(currency);
    }

    @Test
    @DisplayName("All args constructor should work correctly")
    void allArgsConstructor_shouldWorkCorrectly() {
        String name = "Jane Doe";
        String number = "98765432109876";
        String externalNumber = "00298765432109876002";
        CurrencyType currency = CurrencyType.PEN;

        TransferAccountResponse response = new TransferAccountResponse(name, number, externalNumber, currency);

        assertThat(response.getName()).isEqualTo(name);
        assertThat(response.getNumber()).isEqualTo(number);
        assertThat(response.getExternalNumber()).isEqualTo(externalNumber);
        assertThat(response.getCurrency()).isEqualTo(currency);
    }
}
