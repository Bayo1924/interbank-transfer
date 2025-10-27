package com.reto.interbank.read_txt.job.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TransferDetailResponseTest {

    @Test
    void noArgsConstructor_ShouldCreateEmptyTransferDetailResponse() {
        // When
        TransferDetailResponse response = new TransferDetailResponse();

        // Then
        assertNotNull(response);
        assertNull(response.getTransferId());
        assertNull(response.getAccountFrom());
        assertNull(response.getAccountTo());
        assertNull(response.getAmount());
        assertNull(response.getCurrencyType());
        assertNull(response.getRate());
        assertNull(response.getStatus());
        assertNull(response.getOperationDate());
    }

    @Test
    void allArgsConstructor_ShouldCreateTransferDetailResponseWithAllFields() {
        // Given
        String transferId = "TXN001";
        TransferAccountResponse accountFrom = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();
        TransferAccountResponse accountTo = TransferAccountResponse.builder()
                .accountNumber("09876543210987654321")
                .accountType("CHECKING")
                .bankCode("002")
                .bankName("Test Bank 2")
                .build();
        BigDecimal amount = new BigDecimal("100.50");
        CurrencyType currencyType = CurrencyType.USD;
        BigDecimal rate = new BigDecimal("1.0");
        String status = "SUCCESSFUL";
        String operationDate = "2025-01-01";

        // When
        TransferDetailResponse response = new TransferDetailResponse(transferId, accountFrom, accountTo, amount, currencyType, rate, status, operationDate);

        // Then
        assertNotNull(response);
        assertEquals(transferId, response.getTransferId());
        assertEquals(accountFrom, response.getAccountFrom());
        assertEquals(accountTo, response.getAccountTo());
        assertEquals(amount, response.getAmount());
        assertEquals(currencyType, response.getCurrencyType());
        assertEquals(rate, response.getRate());
        assertEquals(status, response.getStatus());
        assertEquals(operationDate, response.getOperationDate());
    }

    @Test
    void builder_ShouldCreateTransferDetailResponseWithAllFields() {
        // Given
        TransferAccountResponse accountFrom = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();
        TransferAccountResponse accountTo = TransferAccountResponse.builder()
                .accountNumber("09876543210987654321")
                .accountType("CHECKING")
                .bankCode("002")
                .bankName("Test Bank 2")
                .build();

        // When
        TransferDetailResponse response = TransferDetailResponse.builder()
                .transferId("TXN001")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.50"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("SUCCESSFUL")
                .operationDate("2025-01-01")
                .build();

        // Then
        assertNotNull(response);
        assertEquals("TXN001", response.getTransferId());
        assertEquals(accountFrom, response.getAccountFrom());
        assertEquals(accountTo, response.getAccountTo());
        assertEquals(new BigDecimal("100.50"), response.getAmount());
        assertEquals(CurrencyType.USD, response.getCurrencyType());
        assertEquals(new BigDecimal("1.0"), response.getRate());
        assertEquals("SUCCESSFUL", response.getStatus());
        assertEquals("2025-01-01", response.getOperationDate());
    }

    @Test
    void builder_ShouldCreateTransferDetailResponseWithNullValues() {
        // When
        TransferDetailResponse response = TransferDetailResponse.builder()
                .transferId(null)
                .accountFrom(null)
                .accountTo(null)
                .amount(null)
                .currencyType(null)
                .rate(null)
                .status(null)
                .operationDate(null)
                .build();

        // Then
        assertNotNull(response);
        assertNull(response.getTransferId());
        assertNull(response.getAccountFrom());
        assertNull(response.getAccountTo());
        assertNull(response.getAmount());
        assertNull(response.getCurrencyType());
        assertNull(response.getRate());
        assertNull(response.getStatus());
        assertNull(response.getOperationDate());
    }

    @Test
    void builder_ShouldCreateTransferDetailResponseWithPartialFields() {
        // When
        TransferDetailResponse response = TransferDetailResponse.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("50.0"))
                .status("PENDING")
                .build();

        // Then
        assertNotNull(response);
        assertEquals("TXN001", response.getTransferId());
        assertNull(response.getAccountFrom());
        assertNull(response.getAccountTo());
        assertEquals(new BigDecimal("50.0"), response.getAmount());
        assertNull(response.getCurrencyType());
        assertNull(response.getRate());
        assertEquals("PENDING", response.getStatus());
        assertNull(response.getOperationDate());
    }

    @Test
    void setters_ShouldSetAllFields() {
        // Given
        TransferDetailResponse response = new TransferDetailResponse();
        String transferId = "TXN002";
        TransferAccountResponse accountFrom = TransferAccountResponse.builder()
                .accountNumber("11111111111111111111")
                .accountType("SAVINGS")
                .bankCode("003")
                .bankName("Test Bank 3")
                .build();
        TransferAccountResponse accountTo = TransferAccountResponse.builder()
                .accountNumber("22222222222222222222")
                .accountType("CHECKING")
                .bankCode("004")
                .bankName("Test Bank 4")
                .build();
        BigDecimal amount = new BigDecimal("200.75");
        CurrencyType currencyType = CurrencyType.EUR;
        BigDecimal rate = new BigDecimal("0.85");
        String status = "FAILED";
        String operationDate = "2025-01-02";

        // When
        response.setTransferId(transferId);
        response.setAccountFrom(accountFrom);
        response.setAccountTo(accountTo);
        response.setAmount(amount);
        response.setCurrencyType(currencyType);
        response.setRate(rate);
        response.setStatus(status);
        response.setOperationDate(operationDate);

        // Then
        assertEquals(transferId, response.getTransferId());
        assertEquals(accountFrom, response.getAccountFrom());
        assertEquals(accountTo, response.getAccountTo());
        assertEquals(amount, response.getAmount());
        assertEquals(currencyType, response.getCurrencyType());
        assertEquals(rate, response.getRate());
        assertEquals(status, response.getStatus());
        assertEquals(operationDate, response.getOperationDate());
    }

    @Test
    void toString_ShouldReturnStringRepresentation() {
        // Given
        TransferDetailResponse response = TransferDetailResponse.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .status("SUCCESSFUL")
                .build();

        // When
        String result = response.toString();

        // Then
        assertNotNull(result);
        assertTrue(result.length() > 0);
    }

    @Test
    void equals_ShouldReturnTrueForSameValues() {
        // Given
        TransferAccountResponse accountFrom = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();
        TransferAccountResponse accountTo = TransferAccountResponse.builder()
                .accountNumber("09876543210987654321")
                .accountType("CHECKING")
                .bankCode("002")
                .bankName("Test Bank 2")
                .build();

        TransferDetailResponse response1 = TransferDetailResponse.builder()
                .transferId("TXN001")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.0"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("SUCCESSFUL")
                .operationDate("2025-01-01")
                .build();

        TransferDetailResponse response2 = TransferDetailResponse.builder()
                .transferId("TXN001")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.0"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("SUCCESSFUL")
                .operationDate("2025-01-01")
                .build();

        // When & Then
        assertEquals(response1, response2);
        assertTrue(response1.equals(response2));
    }

    @Test
    void equals_ShouldReturnFalseForDifferentValues() {
        // Given
        TransferDetailResponse response1 = TransferDetailResponse.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .status("SUCCESSFUL")
                .build();

        TransferDetailResponse response2 = TransferDetailResponse.builder()
                .transferId("TXN002")
                .amount(new BigDecimal("100.0"))
                .status("SUCCESSFUL")
                .build();

        // When & Then
        assertNotEquals(response1, response2);
        assertFalse(response1.equals(response2));
    }

    @Test
    void equals_ShouldReturnFalseForNull() {
        // Given
        TransferDetailResponse response = TransferDetailResponse.builder()
                .transferId("TXN001")
                .build();

        // When & Then
        assertFalse(response.equals(null));
    }

    @Test
    void equals_ShouldReturnTrueForSameInstance() {
        // Given
        TransferDetailResponse response = TransferDetailResponse.builder()
                .transferId("TXN001")
                .build();

        // When & Then
        assertTrue(response.equals(response));
    }

    @Test
    void equals_ShouldReturnFalseForDifferentClass() {
        // Given
        TransferDetailResponse response = TransferDetailResponse.builder()
                .transferId("TXN001")
                .build();

        String differentObject = "Not a TransferDetailResponse";

        // When & Then
        assertFalse(response.equals(differentObject));
    }

    @Test
    void hashCode_ShouldReturnSameHashForSameValues() {
        // Given
        TransferAccountResponse accountFrom = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();
        TransferAccountResponse accountTo = TransferAccountResponse.builder()
                .accountNumber("09876543210987654321")
                .accountType("CHECKING")
                .bankCode("002")
                .bankName("Test Bank 2")
                .build();

        TransferDetailResponse response1 = TransferDetailResponse.builder()
                .transferId("TXN001")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.0"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("SUCCESSFUL")
                .operationDate("2025-01-01")
                .build();

        TransferDetailResponse response2 = TransferDetailResponse.builder()
                .transferId("TXN001")
                .accountFrom(accountFrom)
                .accountTo(accountTo)
                .amount(new BigDecimal("100.0"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("SUCCESSFUL")
                .operationDate("2025-01-01")
                .build();

        // When & Then
        assertEquals(response1.hashCode(), response2.hashCode());
    }

    @Test
    void hashCode_ShouldReturnDifferentHashForDifferentValues() {
        // Given
        TransferDetailResponse response1 = TransferDetailResponse.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .status("SUCCESSFUL")
                .build();

        TransferDetailResponse response2 = TransferDetailResponse.builder()
                .transferId("TXN002")
                .amount(new BigDecimal("100.0"))
                .status("SUCCESSFUL")
                .build();

        // When & Then
        assertNotEquals(response1.hashCode(), response2.hashCode());
    }

    @Test
    void hashCode_ShouldBeConsistent() {
        // Given
        TransferDetailResponse response = TransferDetailResponse.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .status("SUCCESSFUL")
                .build();

        // When
        int hash1 = response.hashCode();
        int hash2 = response.hashCode();

        // Then
        assertEquals(hash1, hash2);
    }
}