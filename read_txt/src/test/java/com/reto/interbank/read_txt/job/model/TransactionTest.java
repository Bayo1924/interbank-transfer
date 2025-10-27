package com.reto.interbank.read_txt.job.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    @Test
    void noArgsConstructor_ShouldCreateEmptyTransaction() {
        // When
        Transaction transaction = new Transaction();

        // Then
        assertNotNull(transaction);
        assertNull(transaction.getTransferId());
        assertNull(transaction.getDate());
        assertNull(transaction.getOriginAccount());
        assertNull(transaction.getDestinationAccount());
        assertNull(transaction.getAmount());
        assertNull(transaction.getCurrency());
    }

    @Test
    void allArgsConstructor_ShouldCreateTransactionWithAllFields() {
        // Given
        String transferId = "TXN001";
        String date = "2025-01-01";
        String originAccount = "12345678901234567890";
        String destinationAccount = "09876543210987654321";
        BigDecimal amount = new BigDecimal("100.50");
        String currency = "USD";

        // When
        Transaction transaction = new Transaction(transferId, date, originAccount, destinationAccount, amount, currency);

        // Then
        assertNotNull(transaction);
        assertEquals(transferId, transaction.getTransferId());
        assertEquals(date, transaction.getDate());
        assertEquals(originAccount, transaction.getOriginAccount());
        assertEquals(destinationAccount, transaction.getDestinationAccount());
        assertEquals(amount, transaction.getAmount());
        assertEquals(currency, transaction.getCurrency());
    }

    @Test
    void builder_ShouldCreateTransactionWithAllFields() {
        // When
        Transaction transaction = Transaction.builder()
                .transferId("TXN001")
                .date("2025-01-01")
                .originAccount("12345678901234567890")
                .destinationAccount("09876543210987654321")
                .amount(new BigDecimal("100.50"))
                .currency("USD")
                .build();

        // Then
        assertNotNull(transaction);
        assertEquals("TXN001", transaction.getTransferId());
        assertEquals("2025-01-01", transaction.getDate());
        assertEquals("12345678901234567890", transaction.getOriginAccount());
        assertEquals("09876543210987654321", transaction.getDestinationAccount());
        assertEquals(new BigDecimal("100.50"), transaction.getAmount());
        assertEquals("USD", transaction.getCurrency());
    }

    @Test
    void builder_ShouldCreateTransactionWithNullValues() {
        // When
        Transaction transaction = Transaction.builder()
                .transferId(null)
                .date(null)
                .originAccount(null)
                .destinationAccount(null)
                .amount(null)
                .currency(null)
                .build();

        // Then
        assertNotNull(transaction);
        assertNull(transaction.getTransferId());
        assertNull(transaction.getDate());
        assertNull(transaction.getOriginAccount());
        assertNull(transaction.getDestinationAccount());
        assertNull(transaction.getAmount());
        assertNull(transaction.getCurrency());
    }

    @Test
    void builder_ShouldCreateTransactionWithPartialFields() {
        // When
        Transaction transaction = Transaction.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("50.0"))
                .build();

        // Then
        assertNotNull(transaction);
        assertEquals("TXN001", transaction.getTransferId());
        assertNull(transaction.getDate());
        assertNull(transaction.getOriginAccount());
        assertNull(transaction.getDestinationAccount());
        assertEquals(new BigDecimal("50.0"), transaction.getAmount());
        assertNull(transaction.getCurrency());
    }

    @Test
    void setters_ShouldSetAllFields() {
        // Given
        Transaction transaction = new Transaction();
        String transferId = "TXN002";
        String date = "2025-01-02";
        String originAccount = "11111111111111111111";
        String destinationAccount = "22222222222222222222";
        BigDecimal amount = new BigDecimal("200.75");
        String currency = "EUR";

        // When
        transaction.setTransferId(transferId);
        transaction.setDate(date);
        transaction.setOriginAccount(originAccount);
        transaction.setDestinationAccount(destinationAccount);
        transaction.setAmount(amount);
        transaction.setCurrency(currency);

        // Then
        assertEquals(transferId, transaction.getTransferId());
        assertEquals(date, transaction.getDate());
        assertEquals(originAccount, transaction.getOriginAccount());
        assertEquals(destinationAccount, transaction.getDestinationAccount());
        assertEquals(amount, transaction.getAmount());
        assertEquals(currency, transaction.getCurrency());
    }

    @Test
    void toString_ShouldReturnStringRepresentation() {
        // Given
        Transaction transaction = Transaction.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        // When
        String result = transaction.toString();

        // Then
        assertNotNull(result);
        assertTrue(result.length() > 0);
    }

    @Test
    void equals_ShouldReturnTrueForSameValues() {
        // Given
        Transaction transaction1 = Transaction.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        Transaction transaction2 = Transaction.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        // When & Then
        assertEquals(transaction1, transaction2);
        assertTrue(transaction1.equals(transaction2));
    }

    @Test
    void equals_ShouldReturnFalseForDifferentValues() {
        // Given
        Transaction transaction1 = Transaction.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        Transaction transaction2 = Transaction.builder()
                .transferId("TXN002")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        // When & Then
        assertNotEquals(transaction1, transaction2);
        assertFalse(transaction1.equals(transaction2));
    }

    @Test
    void equals_ShouldReturnFalseForNull() {
        // Given
        Transaction transaction = Transaction.builder()
                .transferId("TXN001")
                .build();

        // When & Then
        assertFalse(transaction.equals(null));
    }

    @Test
    void equals_ShouldReturnTrueForSameInstance() {
        // Given
        Transaction transaction = Transaction.builder()
                .transferId("TXN001")
                .build();

        // When & Then
        assertTrue(transaction.equals(transaction));
    }

    @Test
    void equals_ShouldReturnFalseForDifferentClass() {
        // Given
        Transaction transaction = Transaction.builder()
                .transferId("TXN001")
                .build();

        String differentObject = "Not a Transaction";

        // When & Then
        assertFalse(transaction.equals(differentObject));
    }

    @Test
    void hashCode_ShouldReturnSameHashForSameValues() {
        // Given
        Transaction transaction1 = Transaction.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        Transaction transaction2 = Transaction.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        // When & Then
        assertEquals(transaction1.hashCode(), transaction2.hashCode());
    }

    @Test
    void hashCode_ShouldReturnDifferentHashForDifferentValues() {
        // Given
        Transaction transaction1 = Transaction.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        Transaction transaction2 = Transaction.builder()
                .transferId("TXN002")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        // When & Then
        assertNotEquals(transaction1.hashCode(), transaction2.hashCode());
    }

    @Test
    void hashCode_ShouldBeConsistent() {
        // Given
        Transaction transaction = Transaction.builder()
                .transferId("TXN001")
                .amount(new BigDecimal("100.0"))
                .currency("USD")
                .build();

        // When
        int hash1 = transaction.hashCode();
        int hash2 = transaction.hashCode();

        // Then
        assertEquals(hash1, hash2);
    }
}
