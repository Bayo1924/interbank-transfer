package com.reto.interbank.transfer.transaction.dto.response;

import com.reto.interbank.transfer.transaction.model.CurrencyType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

class TransferResponseTest {

    private TransferResponse transferResponse;

    @BeforeEach
    void setUp() {
        transferResponse = TransferResponse.builder()
                .transferId("TRANSFER123")
                .accountFrom("12345678901234")
                .accountTo("98765432109876")
                .amount(new BigDecimal("100.50"))
                .currency(CurrencyType.USD)
                .operationDate("2024-01-15")
                .status("PENDING")
                .build();
    }

    @Test
    void testTransferResponseBuilder() {
        assertNotNull(transferResponse);
        assertEquals("TRANSFER123", transferResponse.getTransferId());
        assertEquals("12345678901234", transferResponse.getAccountFrom());
        assertEquals("98765432109876", transferResponse.getAccountTo());
        assertEquals(new BigDecimal("100.50"), transferResponse.getAmount());
        assertEquals(CurrencyType.USD, transferResponse.getCurrency());
        assertEquals("2024-01-15", transferResponse.getOperationDate());
        assertEquals("PENDING", transferResponse.getStatus());
    }

    @Test
    void testTransferResponseAllArgsConstructor() {
        TransferResponse response = new TransferResponse(
                "TRANSFER456",
                "11111111111111",
                "22222222222222",
                new BigDecimal("200.75"),
                CurrencyType.PEN,
                "2024-01-16",
                "COMPLETED"
        );

        assertEquals("TRANSFER456", response.getTransferId());
        assertEquals("11111111111111", response.getAccountFrom());
        assertEquals("22222222222222", response.getAccountTo());
        assertEquals(new BigDecimal("200.75"), response.getAmount());
        assertEquals(CurrencyType.PEN, response.getCurrency());
        assertEquals("2024-01-16", response.getOperationDate());
        assertEquals("COMPLETED", response.getStatus());
    }

    @Test
    void testTransferResponseNoArgsConstructor() {
        TransferResponse response = new TransferResponse();
        assertNotNull(response);
    }

    @Test
    void testTransferResponseSetters() {
        transferResponse.setTransferId("NEW_TRANSFER");
        transferResponse.setAccountFrom("33333333333333");
        transferResponse.setAccountTo("44444444444444");
        transferResponse.setAmount(new BigDecimal("300.00"));
        transferResponse.setCurrency(CurrencyType.PEN);
        transferResponse.setOperationDate("2024-01-17");
        transferResponse.setStatus("FAILED");

        assertEquals("NEW_TRANSFER", transferResponse.getTransferId());
        assertEquals("33333333333333", transferResponse.getAccountFrom());
        assertEquals("44444444444444", transferResponse.getAccountTo());
        assertEquals(new BigDecimal("300.00"), transferResponse.getAmount());
        assertEquals(CurrencyType.PEN, transferResponse.getCurrency());
        assertEquals("2024-01-17", transferResponse.getOperationDate());
        assertEquals("FAILED", transferResponse.getStatus());
    }

    @Test
    void testTransferResponseWithNullValues() {
        TransferResponse responseWithNulls = new TransferResponse();
        responseWithNulls.setTransferId(null);
        responseWithNulls.setAccountFrom(null);
        responseWithNulls.setAccountTo(null);
        responseWithNulls.setAmount(null);
        responseWithNulls.setCurrency(null);
        responseWithNulls.setOperationDate(null);
        responseWithNulls.setStatus(null);

        assertNull(responseWithNulls.getTransferId());
        assertNull(responseWithNulls.getAccountFrom());
        assertNull(responseWithNulls.getAccountTo());
        assertNull(responseWithNulls.getAmount());
        assertNull(responseWithNulls.getCurrency());
        assertNull(responseWithNulls.getOperationDate());
        assertNull(responseWithNulls.getStatus());
    }

    @Test
    void testTransferResponseWithDifferentCurrencies() {
        TransferResponse usdTransfer = TransferResponse.builder()
                .transferId("USD_TRANSFER")
                .accountFrom("11111111111111")
                .accountTo("22222222222222")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .operationDate("2024-01-15")
                .status("PENDING")
                .build();

        TransferResponse penTransfer = TransferResponse.builder()
                .transferId("PEN_TRANSFER")
                .accountFrom("33333333333333")
                .accountTo("44444444444444")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.PEN)
                .operationDate("2024-01-15")
                .status("PENDING")
                .build();

        assertEquals(CurrencyType.USD, usdTransfer.getCurrency());
        assertEquals(CurrencyType.PEN, penTransfer.getCurrency());
        assertNotEquals(usdTransfer.getCurrency(), penTransfer.getCurrency());
    }

    @Test
    void testTransferResponseWithDifferentStatuses() {
        TransferResponse pendingTransfer = TransferResponse.builder()
                .transferId("PENDING_TRANSFER")
                .accountFrom("11111111111111")
                .accountTo("22222222222222")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .operationDate("2024-01-15")
                .status("PENDING")
                .build();

        TransferResponse completedTransfer = TransferResponse.builder()
                .transferId("COMPLETED_TRANSFER")
                .accountFrom("33333333333333")
                .accountTo("44444444444444")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .operationDate("2024-01-15")
                .status("COMPLETED")
                .build();

        TransferResponse failedTransfer = TransferResponse.builder()
                .transferId("FAILED_TRANSFER")
                .accountFrom("55555555555555")
                .accountTo("66666666666666")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .operationDate("2024-01-15")
                .status("FAILED")
                .build();

        assertEquals("PENDING", pendingTransfer.getStatus());
        assertEquals("COMPLETED", completedTransfer.getStatus());
        assertEquals("FAILED", failedTransfer.getStatus());
        assertNotEquals(pendingTransfer.getStatus(), completedTransfer.getStatus());
        assertNotEquals(completedTransfer.getStatus(), failedTransfer.getStatus());
    }

    @Test
    void testTransferResponseWithDifferentAmounts() {
        TransferResponse smallAmount = TransferResponse.builder()
                .transferId("SMALL_TRANSFER")
                .accountFrom("11111111111111")
                .accountTo("22222222222222")
                .amount(new BigDecimal("0.01"))
                .currency(CurrencyType.USD)
                .operationDate("2024-01-15")
                .status("PENDING")
                .build();

        TransferResponse largeAmount = TransferResponse.builder()
                .transferId("LARGE_TRANSFER")
                .accountFrom("33333333333333")
                .accountTo("44444444444444")
                .amount(new BigDecimal("999999.99"))
                .currency(CurrencyType.USD)
                .operationDate("2024-01-15")
                .status("PENDING")
                .build();

        assertEquals(new BigDecimal("0.01"), smallAmount.getAmount());
        assertEquals(new BigDecimal("999999.99"), largeAmount.getAmount());
        assertTrue(smallAmount.getAmount().compareTo(largeAmount.getAmount()) < 0);
    }

    @Test
    void testTransferResponseEqualsAndHashCode() {
        TransferResponse response1 = TransferResponse.builder()
                .transferId("SAME_TRANSFER")
                .accountFrom("11111111111111")
                .accountTo("22222222222222")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .operationDate("2024-01-15")
                .status("PENDING")
                .build();

        TransferResponse response2 = TransferResponse.builder()
                .transferId("SAME_TRANSFER")
                .accountFrom("11111111111111")
                .accountTo("22222222222222")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .operationDate("2024-01-15")
                .status("PENDING")
                .build();

        TransferResponse response3 = TransferResponse.builder()
                .transferId("DIFFERENT_TRANSFER")
                .accountFrom("33333333333333")
                .accountTo("44444444444444")
                .amount(new BigDecimal("200.00"))
                .currency(CurrencyType.PEN)
                .operationDate("2024-01-16")
                .status("COMPLETED")
                .build();

        assertNotEquals(response1, response2);
        assertNotEquals(response1.hashCode(), response2.hashCode());
        assertNotEquals(response1, response3);
        assertNotEquals(response1.hashCode(), response3.hashCode());
    }

    @Test
    void testTransferResponseToString() {
        String toString = transferResponse.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("TransferResponse"));
    }
}
