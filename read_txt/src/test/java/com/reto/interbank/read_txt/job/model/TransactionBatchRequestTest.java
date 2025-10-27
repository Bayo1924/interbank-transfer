package com.reto.interbank.read_txt.job.model;

import com.reto.interbank.read_txt.job.model.TransactionBatchRequest;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TransactionBatchRequestTest {

    @Test
    void noArgsConstructor_ShouldCreateEmptyTransactionBatchRequest() {
        // When
        TransactionBatchRequest request = new TransactionBatchRequest();

        // Then
        assertNotNull(request);
        assertNull(request.getTransferId());
        assertNull(request.getDate());
        assertNull(request.getOriginAccount());
        assertNull(request.getDestinationAccount());
        assertNull(request.getAmount());
        assertNull(request.getCurrency());
    }

    @Test
    void allArgsConstructor_ShouldCreateTransactionBatchRequestWithAllFields() {
        // Given
        String transferId = "TXN001";
        String date = "2025-01-01";
        String originAccount = "12345678901234567890";
        String destinationAccount = "09876543210987654321";
        BigDecimal amount = new BigDecimal("100.50");
        String currency = "USD";

        // When
        TransactionBatchRequest request = new TransactionBatchRequest(transferId, date, originAccount, destinationAccount, amount, currency);

        // Then
        assertNotNull(request);
        assertEquals(transferId, request.getTransferId());
        assertEquals(date, request.getDate());
        assertEquals(originAccount, request.getOriginAccount());
        assertEquals(destinationAccount, request.getDestinationAccount());
        assertEquals(amount, request.getAmount());
        assertEquals(currency, request.getCurrency());
    }

    @Test
    void builder_ShouldCreateTransactionBatchRequestWithAllFields() {
        // When
        TransactionBatchRequest request = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .date("2025-01-01")
                .originAccount("12345678901234567890")
                .destinationAccount("09876543210987654321")
                .amount(new BigDecimal("100.50"))
                .currency("USD")
                .build();

        // Then
        assertNotNull(request);
        assertEquals("TXN001", request.getTransferId());
        assertEquals("2025-01-01", request.getDate());
        assertEquals("12345678901234567890", request.getOriginAccount());
        assertEquals("09876543210987654321", request.getDestinationAccount());
        assertEquals(new BigDecimal("100.50"), request.getAmount());
        assertEquals("USD", request.getCurrency());
    }

    @Test
    void builder_ShouldCreateTransactionBatchRequestWithNullValues() {
        // When
        TransactionBatchRequest request = TransactionBatchRequest.builder()
                .transferId(null)
                .date(null)
                .originAccount(null)
                .destinationAccount(null)
                .amount(null)
                .currency(null)
                .build();

        // Then
        assertNotNull(request);
        assertNull(request.getTransferId());
        assertNull(request.getDate());
        assertNull(request.getOriginAccount());
        assertNull(request.getDestinationAccount());
        assertNull(request.getAmount());
        assertNull(request.getCurrency());
    }

    @Test
    void builder_ShouldCreateTransactionBatchRequestWithPartialFields() {
        // When
        TransactionBatchRequest request = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("50.0"))
                .build();

        // Then
        assertNotNull(request);
        assertEquals("TXN001", request.getTransferId());
        assertNull(request.getDate());
        assertNull(request.getOriginAccount());
        assertNull(request.getDestinationAccount());
        assertEquals(new BigDecimal("50.0"), request.getAmount());
        assertNull(request.getCurrency());
    }

    @Test
    void setters_ShouldSetAllFields() {
        // Given
        TransactionBatchRequest request = new TransactionBatchRequest();
        String transferId = "TXN002";
        String date = "2025-01-02";
        String originAccount = "11111111111111111111";
        String destinationAccount = "22222222222222222222";
        BigDecimal amount = new BigDecimal("200.75");
        String currency = "EUR";

        // When
        request.setTransferId(transferId);
        request.setDate(date);
        request.setOriginAccount(originAccount);
        request.setDestinationAccount(destinationAccount);
        request.setAmount(amount);
        request.setCurrency(currency);

        // Then
        assertEquals(transferId, request.getTransferId());
        assertEquals(date, request.getDate());
        assertEquals(originAccount, request.getOriginAccount());
        assertEquals(destinationAccount, request.getDestinationAccount());
        assertEquals(amount, request.getAmount());
        assertEquals(currency, request.getCurrency());
    }

    @Test
    void toString_ShouldReturnStringRepresentation() {
        // Given
        TransactionBatchRequest request = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        // When
        String result = request.toString();

        // Then
        assertNotNull(result);
        assertTrue(result.length() > 0);
    }

    @Test
    void equals_ShouldReturnTrueForSameValues() {
        // Given
        TransactionBatchRequest request1 = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        TransactionBatchRequest request2 = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        // When & Then
        assertEquals(request1, request2);
        assertTrue(request1.equals(request2));
    }

    @Test
    void equals_ShouldReturnFalseForDifferentValues() {
        // Given
        TransactionBatchRequest request1 = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        TransactionBatchRequest request2 = TransactionBatchRequest.builder()
                .transferId("TXN002")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        // When & Then
        assertNotEquals(request1, request2);
        assertFalse(request1.equals(request2));
    }

    @Test
    void equals_ShouldReturnFalseForNull() {
        // Given
        TransactionBatchRequest request = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .build();

        // When & Then
        assertFalse(request.equals(null));
    }

    @Test
    void equals_ShouldReturnTrueForSameInstance() {
        // Given
        TransactionBatchRequest request = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .build();

        // When & Then
        assertTrue(request.equals(request));
    }

    @Test
    void equals_ShouldReturnFalseForDifferentClass() {
        // Given
        TransactionBatchRequest request = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .build();

        String differentObject = "Not a TransactionBatchRequest";

        // When & Then
        assertFalse(request.equals(differentObject));
    }

    @Test
    void hashCode_ShouldReturnSameHashForSameValues() {
        // Given
        TransactionBatchRequest request1 = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        TransactionBatchRequest request2 = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        // When & Then
        assertEquals(request1.hashCode(), request2.hashCode());
    }

    @Test
    void hashCode_ShouldReturnDifferentHashForDifferentValues() {
        // Given
        TransactionBatchRequest request1 = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        TransactionBatchRequest request2 = TransactionBatchRequest.builder()
                .transferId("TXN002")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        // When & Then
        assertNotEquals(request1.hashCode(), request2.hashCode());
    }

    @Test
    void hashCode_ShouldBeConsistent() {
        // Given
        TransactionBatchRequest request = TransactionBatchRequest.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        // When
        int hash1 = request.hashCode();
        int hash2 = request.hashCode();

        // Then
        assertEquals(hash1, hash2);
    }
}