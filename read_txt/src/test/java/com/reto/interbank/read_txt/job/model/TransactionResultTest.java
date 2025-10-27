package com.reto.interbank.read_txt.job.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransactionResultTest {

    @Test
    void noArgsConstructor_ShouldCreateEmptyTransactionResult() {
        // When
        TransactionResult result = new TransactionResult();

        // Then
        assertNotNull(result);
        assertNull(result.getTransferId());
        assertNull(result.getCode());
        assertNull(result.getMessage());
    }

    @Test
    void allArgsConstructor_ShouldCreateTransactionResultWithAllFields() {
        // Given
        String transferId = "TXN001";
        String code = "00";
        String message = "SUCCESS";

        // When
        TransactionResult result = new TransactionResult(transferId, code, message);

        // Then
        assertNotNull(result);
        assertEquals(transferId, result.getTransferId());
        assertEquals(code, result.getCode());
        assertEquals(message, result.getMessage());
    }

    @Test
    void builder_ShouldCreateTransactionResultWithAllFields() {
        // When
        TransactionResult result = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("SUCCESS")
                .build();

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("00", result.getCode());
        assertEquals("SUCCESS", result.getMessage());
    }

    @Test
    void builder_ShouldCreateTransactionResultWithNullValues() {
        // When
        TransactionResult result = TransactionResult.builder()
                .transferId(null)
                .code(null)
                .message(null)
                .build();

        // Then
        assertNotNull(result);
        assertNull(result.getTransferId());
        assertNull(result.getCode());
        assertNull(result.getMessage());
    }

    @Test
    void builder_ShouldCreateTransactionResultWithPartialFields() {
        // When
        TransactionResult result = TransactionResult.builder()
                .transferId("TXN001")
                .code("99")
                .build();

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertNull(result.getMessage());
    }

    @Test
    void setters_ShouldSetAllFields() {
        // Given
        TransactionResult result = new TransactionResult();
        String transferId = "TXN002";
        String code = "01";
        String message = "ERROR";

        // When
        result.setTransferId(transferId);
        result.setCode(code);
        result.setMessage(message);

        // Then
        assertEquals(transferId, result.getTransferId());
        assertEquals(code, result.getCode());
        assertEquals(message, result.getMessage());
    }

    @Test
    void toString_ShouldReturnStringRepresentation() {
        // Given
        TransactionResult result = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("SUCCESS")
                .build();

        // When
        String resultString = result.toString();

        // Then
        assertNotNull(resultString);
        assertTrue(resultString.length() > 0);
    }

    @Test
    void equals_ShouldReturnTrueForSameValues() {
        // Given
        TransactionResult result1 = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("SUCCESS")
                .build();

        TransactionResult result2 = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("SUCCESS")
                .build();

        // When & Then
        assertEquals(result1, result2);
        assertTrue(result1.equals(result2));
    }

    @Test
    void equals_ShouldReturnFalseForDifferentValues() {
        // Given
        TransactionResult result1 = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("SUCCESS")
                .build();

        TransactionResult result2 = TransactionResult.builder()
                .transferId("TXN002")
                .code("00")
                .message("SUCCESS")
                .build();

        // When & Then
        assertNotEquals(result1, result2);
        assertFalse(result1.equals(result2));
    }

    @Test
    void equals_ShouldReturnFalseForNull() {
        // Given
        TransactionResult result = TransactionResult.builder()
                .transferId("TXN001")
                .build();

        // When & Then
        assertFalse(result.equals(null));
    }

    @Test
    void equals_ShouldReturnTrueForSameInstance() {
        // Given
        TransactionResult result = TransactionResult.builder()
                .transferId("TXN001")
                .build();

        // When & Then
        assertTrue(result.equals(result));
    }

    @Test
    void equals_ShouldReturnFalseForDifferentClass() {
        // Given
        TransactionResult result = TransactionResult.builder()
                .transferId("TXN001")
                .build();

        String differentObject = "Not a TransactionResult";

        // When & Then
        assertFalse(result.equals(differentObject));
    }

    @Test
    void hashCode_ShouldReturnSameHashForSameValues() {
        // Given
        TransactionResult result1 = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("SUCCESS")
                .build();

        TransactionResult result2 = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("SUCCESS")
                .build();

        // When & Then
        assertEquals(result1.hashCode(), result2.hashCode());
    }

    @Test
    void hashCode_ShouldReturnDifferentHashForDifferentValues() {
        // Given
        TransactionResult result1 = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("SUCCESS")
                .build();

        TransactionResult result2 = TransactionResult.builder()
                .transferId("TXN002")
                .code("00")
                .message("SUCCESS")
                .build();

        // When & Then
        assertNotEquals(result1.hashCode(), result2.hashCode());
    }

    @Test
    void hashCode_ShouldBeConsistent() {
        // Given
        TransactionResult result = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("SUCCESS")
                .build();

        // When
        int hash1 = result.hashCode();
        int hash2 = result.hashCode();

        // Then
        assertEquals(hash1, hash2);
    }
}