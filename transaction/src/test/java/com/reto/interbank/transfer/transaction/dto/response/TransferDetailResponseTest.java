package com.reto.interbank.transfer.transaction.dto.response;

import com.reto.interbank.transfer.transaction.model.CurrencyType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

class TransferDetailResponseTest {

    private TransferDetailResponse transferDetailResponse;
    private TransferAccountResponse accountFrom;
    private TransferAccountResponse accountTo;

    @BeforeEach
    void setUp() {
        accountFrom = TransferAccountResponse.builder()
                .name("John Doe")
                .number("12345678901234")
                .externalNumber("EXT123456")
                .currency(CurrencyType.USD)
                .build();

        accountTo = TransferAccountResponse.builder()
                .name("Jane Smith")
                .number("98765432109876")
                .externalNumber("EXT987654")
                .currency(CurrencyType.USD)
                .build();

        transferDetailResponse = TransferDetailResponse.builder()
                .transferId("TRANSFER123")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.50"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();
    }

    @Test
    void testTransferDetailResponseBuilder() {
        assertNotNull(transferDetailResponse);
        assertEquals("TRANSFER123", transferDetailResponse.getTransferId());
        assertEquals(accountFrom, transferDetailResponse.getAccountFrom());
        assertEquals(accountTo, transferDetailResponse.getAccountTo());
        assertEquals(new BigDecimal("100.50"), transferDetailResponse.getAmount());
        assertEquals(CurrencyType.USD, transferDetailResponse.getCurrencyType());
        assertEquals(new BigDecimal("1.0"), transferDetailResponse.getRate());
        assertEquals("PENDING", transferDetailResponse.getStatus());
        assertEquals("2024-01-15", transferDetailResponse.getOperationDate());
    }

    @Test
    void testTransferDetailResponseAllArgsConstructor() {
        TransferAccountResponse newAccountFrom = TransferAccountResponse.builder()
                .name("New From")
                .number("11111111111111")
                .externalNumber("NEW_FROM_EXT")
                .currency(CurrencyType.PEN)
                .build();

        TransferAccountResponse newAccountTo = TransferAccountResponse.builder()
                .name("New To")
                .number("22222222222222")
                .externalNumber("NEW_TO_EXT")
                .currency(CurrencyType.PEN)
                .build();

        TransferDetailResponse response = new TransferDetailResponse(
                "TRANSFER456",
                newAccountFrom,
                newAccountTo,
                new BigDecimal("200.75"),
                CurrencyType.PEN,
                new BigDecimal("3.8"),
                "COMPLETED",
                "2024-01-16"
        );

        assertEquals("TRANSFER456", response.getTransferId());
        assertEquals(newAccountFrom, response.getAccountFrom());
        assertEquals(newAccountTo, response.getAccountTo());
        assertEquals(new BigDecimal("200.75"), response.getAmount());
        assertEquals(CurrencyType.PEN, response.getCurrencyType());
        assertEquals(new BigDecimal("3.8"), response.getRate());
        assertEquals("COMPLETED", response.getStatus());
        assertEquals("2024-01-16", response.getOperationDate());
    }

    @Test
    void testTransferDetailResponseNoArgsConstructor() {
        TransferDetailResponse response = new TransferDetailResponse();
        assertNotNull(response);
    }

    @Test
    void testTransferDetailResponseSetters() {
        TransferAccountResponse newAccountFrom = TransferAccountResponse.builder()
                .name("Updated From")
                .number("33333333333333")
                .externalNumber("UPDATED_FROM_EXT")
                .currency(CurrencyType.PEN)
                .build();

        TransferAccountResponse newAccountTo = TransferAccountResponse.builder()
                .name("Updated To")
                .number("44444444444444")
                .externalNumber("UPDATED_TO_EXT")
                .currency(CurrencyType.PEN)
                .build();

        transferDetailResponse.setTransferId("UPDATED_TRANSFER");
        transferDetailResponse.setAccountFrom(newAccountFrom);
        transferDetailResponse.setAccountTo(newAccountTo);
        transferDetailResponse.setAmount(new BigDecimal("300.00"));
        transferDetailResponse.setCurrencyType(CurrencyType.PEN);
        transferDetailResponse.setRate(new BigDecimal("3.8"));
        transferDetailResponse.setStatus("FAILED");
        transferDetailResponse.setOperationDate("2024-01-17");

        assertEquals("UPDATED_TRANSFER", transferDetailResponse.getTransferId());
        assertEquals(newAccountFrom, transferDetailResponse.getAccountFrom());
        assertEquals(newAccountTo, transferDetailResponse.getAccountTo());
        assertEquals(new BigDecimal("300.00"), transferDetailResponse.getAmount());
        assertEquals(CurrencyType.PEN, transferDetailResponse.getCurrencyType());
        assertEquals(new BigDecimal("3.8"), transferDetailResponse.getRate());
        assertEquals("FAILED", transferDetailResponse.getStatus());
        assertEquals("2024-01-17", transferDetailResponse.getOperationDate());
    }

    @Test
    void testTransferDetailResponseWithNullValues() {
        TransferDetailResponse responseWithNulls = new TransferDetailResponse();
        responseWithNulls.setTransferId(null);
        responseWithNulls.setAccountFrom(null);
        responseWithNulls.setAccountTo(null);
        responseWithNulls.setAmount(null);
        responseWithNulls.setCurrencyType(null);
        responseWithNulls.setRate(null);
        responseWithNulls.setStatus(null);
        responseWithNulls.setOperationDate(null);

        assertNull(responseWithNulls.getTransferId());
        assertNull(responseWithNulls.getAccountFrom());
        assertNull(responseWithNulls.getAccountTo());
        assertNull(responseWithNulls.getAmount());
        assertNull(responseWithNulls.getCurrencyType());
        assertNull(responseWithNulls.getRate());
        assertNull(responseWithNulls.getStatus());
        assertNull(responseWithNulls.getOperationDate());
    }

    @Test
    void testTransferDetailResponseWithDifferentCurrencies() {
        TransferDetailResponse usdTransfer = TransferDetailResponse.builder()
                .transferId("USD_TRANSFER")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        TransferDetailResponse penTransfer = TransferDetailResponse.builder()
                .transferId("PEN_TRANSFER")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.PEN)
                .rate(new BigDecimal("3.8"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        assertEquals(CurrencyType.USD, usdTransfer.getCurrencyType());
        assertEquals(CurrencyType.PEN, penTransfer.getCurrencyType());
        assertNotEquals(usdTransfer.getCurrencyType(), penTransfer.getCurrencyType());
    }

    @Test
    void testTransferDetailResponseWithDifferentStatuses() {
        TransferDetailResponse pendingTransfer = TransferDetailResponse.builder()
                .transferId("PENDING_TRANSFER")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        TransferDetailResponse completedTransfer = TransferDetailResponse.builder()
                .transferId("COMPLETED_TRANSFER")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("COMPLETED")
                .operationDate("2024-01-15")
                .build();

        TransferDetailResponse failedTransfer = TransferDetailResponse.builder()
                .transferId("FAILED_TRANSFER")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("FAILED")
                .operationDate("2024-01-15")
                .build();

        assertEquals("PENDING", pendingTransfer.getStatus());
        assertEquals("COMPLETED", completedTransfer.getStatus());
        assertEquals("FAILED", failedTransfer.getStatus());
        assertNotEquals(pendingTransfer.getStatus(), completedTransfer.getStatus());
        assertNotEquals(completedTransfer.getStatus(), failedTransfer.getStatus());
    }

    @Test
    void testTransferDetailResponseWithDifferentRates() {
        TransferDetailResponse usdTransfer = TransferDetailResponse.builder()
                .transferId("USD_TRANSFER")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        TransferDetailResponse penTransfer = TransferDetailResponse.builder()
                .transferId("PEN_TRANSFER")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.PEN)
                .rate(new BigDecimal("3.8"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        assertEquals(new BigDecimal("1.0"), usdTransfer.getRate());
        assertEquals(new BigDecimal("3.8"), penTransfer.getRate());
        assertTrue(usdTransfer.getRate().compareTo(penTransfer.getRate()) < 0);
    }

    @Test
    void testTransferDetailResponseEqualsAndHashCode() {
        TransferDetailResponse response1 = TransferDetailResponse.builder()
                .transferId("SAME_TRANSFER")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        TransferDetailResponse response2 = TransferDetailResponse.builder()
                .transferId("SAME_TRANSFER")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        TransferDetailResponse response3 = TransferDetailResponse.builder()
                .transferId("DIFFERENT_TRANSFER")
                .accountFrom(accountTo)
                .accountTo(accountFrom)
                .amount(new BigDecimal("200.00"))
                .currencyType(CurrencyType.PEN)
                .rate(new BigDecimal("3.8"))
                .status("COMPLETED")
                .operationDate("2024-01-16")
                .build();

        assertNotEquals(response1, response2);
        assertNotEquals(response1.hashCode(), response2.hashCode());
        assertNotEquals(response1, response3);
        assertNotEquals(response1.hashCode(), response3.hashCode());
    }

    @Test
    void testTransferDetailResponseToString() {
        String toString = transferDetailResponse.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("TransferDetailResponse"));
    }
}
