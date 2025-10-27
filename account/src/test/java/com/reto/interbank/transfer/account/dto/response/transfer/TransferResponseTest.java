package com.reto.interbank.transfer.account.dto.response.transfer;

import com.reto.interbank.transfer.account.model.CurrencyType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class TransferResponseTest {

    @Test
    @DisplayName("Builder should create TransferResponse correctly")
    void builder_shouldCreateTransferResponseCorrectly() {
        String transferId = "transfer-123";
        TransferAccountResponse accountFrom = TransferAccountResponse.builder()
                .name("John Doe")
                .number("12345678901234")
                .externalNumber("00112345678901234001")
                .currency(CurrencyType.USD)
                .build();
        TransferAccountResponse accountTo = TransferAccountResponse.builder()
                .name("Jane Doe")
                .number("98765432109876")
                .externalNumber("00298765432109876002")
                .currency(CurrencyType.PEN)
                .build();
        BigDecimal amount = new BigDecimal("100.00");
        CurrencyType currencyType = CurrencyType.USD;
        BigDecimal rate = new BigDecimal("3.50");
        String status = "SUCCESSFUL";
        String operationDate = "2023-12-01 10:30:00";

        TransferResponse response = TransferResponse.builder()
                .transferId(transferId)
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(amount)
                .currencyType(currencyType)
                .rate(rate)
                .status(status)
                .operationDate(operationDate)
                .build();

        assertThat(response.getTransferId()).isEqualTo(transferId);
        assertThat(response.getAccountFrom()).isEqualTo(accountFrom);
        assertThat(response.getAccountTo()).isEqualTo(accountTo);
        assertThat(response.getAmount()).isEqualTo(amount);
        assertThat(response.getCurrencyType()).isEqualTo(currencyType);
        assertThat(response.getRate()).isEqualTo(rate);
        assertThat(response.getStatus()).isEqualTo(status);
        assertThat(response.getOperationDate()).isEqualTo(operationDate);
    }

    @Test
    @DisplayName("All args constructor should work correctly")
    void allArgsConstructor_shouldWorkCorrectly() {
        String transferId = "transfer-456";
        TransferAccountResponse accountFrom = TransferAccountResponse.builder()
                .name("Alice Smith")
                .number("11111111111111")
                .externalNumber("00111111111111111001")
                .currency(CurrencyType.USD)
                .build();
        TransferAccountResponse accountTo = TransferAccountResponse.builder()
                .name("Bob Johnson")
                .number("22222222222222")
                .externalNumber("00222222222222222002")
                .currency(CurrencyType.PEN)
                .build();
        BigDecimal amount = new BigDecimal("250.00");
        CurrencyType currencyType = CurrencyType.USD;
        BigDecimal rate = new BigDecimal("3.75");
        String status = "SUCCESSFUL";
        String operationDate = "2023-12-02 14:45:30";

        TransferResponse response = new TransferResponse(transferId, accountFrom, accountTo, amount, 
                currencyType, rate, status, operationDate);

        assertThat(response.getTransferId()).isEqualTo(transferId);
        assertThat(response.getAccountFrom()).isEqualTo(accountFrom);
        assertThat(response.getAccountTo()).isEqualTo(accountTo);
        assertThat(response.getAmount()).isEqualTo(amount);
        assertThat(response.getCurrencyType()).isEqualTo(currencyType);
        assertThat(response.getRate()).isEqualTo(rate);
        assertThat(response.getStatus()).isEqualTo(status);
        assertThat(response.getOperationDate()).isEqualTo(operationDate);
    }

}
