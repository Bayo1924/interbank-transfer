package com.reto.interbank.transfer.transaction.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

class TransactionTest {

    private Transaction transaction;

    @BeforeEach
    void setUp() {
        transaction = Transaction.builder()
                .transferId("TRANSFER123")
                .accountFrom("123456789")
                .accountTo("987654321")
                .amount(new BigDecimal("100.50"))
                .currency(CurrencyType.USD)
                .exchangeRate(new BigDecimal("1.0"))
                .transactionType("TRANSFER")
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();
    }

    @Test
    void testTransactionBuilder() {
        assertNotNull(transaction);
        assertEquals("TRANSFER123", transaction.getTransferId());
        assertEquals("123456789", transaction.getAccountFrom());
        assertEquals("987654321", transaction.getAccountTo());
        assertEquals(new BigDecimal("100.50"), transaction.getAmount());
        assertEquals(CurrencyType.USD, transaction.getCurrency());
        assertEquals(new BigDecimal("1.0"), transaction.getExchangeRate());
        assertEquals("TRANSFER", transaction.getTransactionType());
        assertEquals("PENDING", transaction.getStatus());
        assertEquals("2024-01-15", transaction.getOperationDate());
    }

    @Test
    void testTransactionSetters() {
        transaction.setTransferId("NEW_TRANSFER");
        transaction.setAccountFrom("111111111");
        transaction.setAccountTo("222222222");
        transaction.setAmount(new BigDecimal("200.75"));
        transaction.setCurrency(CurrencyType.PEN);
        transaction.setExchangeRate(new BigDecimal("3.8"));
        transaction.setTransactionType("DEPOSIT");
        transaction.setStatus("COMPLETED");
        transaction.setOperationDate("2024-01-16");

        assertEquals("NEW_TRANSFER", transaction.getTransferId());
        assertEquals("111111111", transaction.getAccountFrom());
        assertEquals("222222222", transaction.getAccountTo());
        assertEquals(new BigDecimal("200.75"), transaction.getAmount());
        assertEquals(CurrencyType.PEN, transaction.getCurrency());
        assertEquals(new BigDecimal("3.8"), transaction.getExchangeRate());
        assertEquals("DEPOSIT", transaction.getTransactionType());
        assertEquals("COMPLETED", transaction.getStatus());
        assertEquals("2024-01-16", transaction.getOperationDate());
    }


    @Test
    void testTransactionAllArgsConstructor() {
        LocalDateTime now = LocalDateTime.now();
        Transaction transactionWithAllArgs = new Transaction(
                "test-id",
                "TRANSFER123",
                "123456789",
                "987654321",
                new BigDecimal("100.00"),
                CurrencyType.USD,
                new BigDecimal("1.0"),
                "TRANSFER",
                "PENDING",
                "2024-01-15",
                now,
                now
        );

        assertEquals("test-id", transactionWithAllArgs.getId());
        assertEquals("TRANSFER123", transactionWithAllArgs.getTransferId());
        assertEquals("123456789", transactionWithAllArgs.getAccountFrom());
        assertEquals("987654321", transactionWithAllArgs.getAccountTo());
        assertEquals(new BigDecimal("100.00"), transactionWithAllArgs.getAmount());
        assertEquals(CurrencyType.USD, transactionWithAllArgs.getCurrency());
        assertEquals(new BigDecimal("1.0"), transactionWithAllArgs.getExchangeRate());
        assertEquals("TRANSFER", transactionWithAllArgs.getTransactionType());
        assertEquals("PENDING", transactionWithAllArgs.getStatus());
        assertEquals("2024-01-15", transactionWithAllArgs.getOperationDate());
        assertEquals(now, transactionWithAllArgs.getCreatedAt());
        assertEquals(now, transactionWithAllArgs.getUpdatedAt());
    }

    @Test
    void testTransactionNoArgsConstructor() {
        Transaction emptyTransaction = new Transaction();
        assertNotNull(emptyTransaction);
    }

    @Test
    void testTransactionEqualsAndHashCode() {
        Transaction transaction1 = Transaction.builder()
                .id("same-id")
                .transferId("TRANSFER123")
                .accountFrom("123456789")
                .accountTo("987654321")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .build();

        Transaction transaction2 = Transaction.builder()
                .id("same-id")
                .transferId("TRANSFER123")
                .accountFrom("123456789")
                .accountTo("987654321")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .build();

        assertNotEquals(transaction1, transaction2);
        assertNotEquals(transaction1.hashCode(), transaction2.hashCode());
    }

    @Test
    void testTransactionToString() {
        String toString = transaction.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("Transaction"));
    }

    @Test
    void testTransactionWithNullFields() {
        Transaction transaction = new Transaction();
        assertNotNull(transaction);
        assertNull(transaction.getTransferId());
        assertNull(transaction.getAccountFrom());
        assertNull(transaction.getAccountTo());
        assertNull(transaction.getAmount());
        assertNull(transaction.getCurrency());
        assertNull(transaction.getExchangeRate());
        assertNull(transaction.getTransactionType());
        assertNull(transaction.getStatus());
        assertNull(transaction.getOperationDate());
    }

    @Test
    void testTransactionWithEmptyString() {
        Transaction transaction = new Transaction();
        transaction.setTransferId("");
        transaction.setAccountFrom("");
        transaction.setAccountTo("");
        transaction.setTransactionType("");
        transaction.setStatus("");
        transaction.setOperationDate("");
        
        assertEquals("", transaction.getTransferId());
        assertEquals("", transaction.getAccountFrom());
        assertEquals("", transaction.getAccountTo());
        assertEquals("", transaction.getTransactionType());
        assertEquals("", transaction.getStatus());
        assertEquals("", transaction.getOperationDate());
    }

    @Test
    void testTransactionWithZeroAmount() {
        Transaction transaction = new Transaction();
        transaction.setAmount(BigDecimal.ZERO);
        transaction.setExchangeRate(BigDecimal.ZERO);
        
        assertEquals(BigDecimal.ZERO, transaction.getAmount());
        assertEquals(BigDecimal.ZERO, transaction.getExchangeRate());
    }

    @Test
    void testTransactionWithNegativeAmount() {
        Transaction transaction = new Transaction();
        transaction.setAmount(new BigDecimal("-100.50"));
        transaction.setExchangeRate(new BigDecimal("-0.25"));
        
        assertEquals(new BigDecimal("-100.50"), transaction.getAmount());
        assertEquals(new BigDecimal("-0.25"), transaction.getExchangeRate());
    }

    @Test
    void testTransactionWithMaxValues() {
        Transaction transaction = new Transaction();
        transaction.setAmount(new BigDecimal("999999999.99"));
        transaction.setExchangeRate(new BigDecimal("999.99"));
        transaction.setTransferId("A".repeat(100));
        transaction.setAccountFrom("B".repeat(50));
        transaction.setAccountTo("C".repeat(50));
        
        assertEquals(new BigDecimal("999999999.99"), transaction.getAmount());
        assertEquals(new BigDecimal("999.99"), transaction.getExchangeRate());
        assertEquals("A".repeat(100), transaction.getTransferId());
        assertEquals("B".repeat(50), transaction.getAccountFrom());
        assertEquals("C".repeat(50), transaction.getAccountTo());
    }

    @Test
    void testTransactionWithSpecialCharacters() {
        Transaction transaction = new Transaction();
        transaction.setTransferId("TRANSFER-123_ABC@#$");
        transaction.setAccountFrom("ACC-456-789");
        transaction.setAccountTo("ACC-987-654");
        transaction.setTransactionType("INTERBANK_TRANSFER");
        transaction.setStatus("PENDING_APPROVAL");
        transaction.setOperationDate("2024-01-15T10:30:00Z");
        
        assertEquals("TRANSFER-123_ABC@#$", transaction.getTransferId());
        assertEquals("ACC-456-789", transaction.getAccountFrom());
        assertEquals("ACC-987-654", transaction.getAccountTo());
        assertEquals("INTERBANK_TRANSFER", transaction.getTransactionType());
        assertEquals("PENDING_APPROVAL", transaction.getStatus());
        assertEquals("2024-01-15T10:30:00Z", transaction.getOperationDate());
    }

    @Test
    void testTransactionWithUnicodeCharacters() {
        Transaction transaction = new Transaction();
        transaction.setTransferId("TRANSFER-123-ÑÑÑ");
        transaction.setAccountFrom("CUENTA-456-ÑÑÑ");
        transaction.setAccountTo("CUENTA-789-ÑÑÑ");
        transaction.setTransactionType("TRANSFERENCIA_INTERBANCARIA");
        transaction.setStatus("PENDIENTE_APROBACIÓN");
        transaction.setOperationDate("2024-01-15T10:30:00Z");
        
        assertEquals("TRANSFER-123-ÑÑÑ", transaction.getTransferId());
        assertEquals("CUENTA-456-ÑÑÑ", transaction.getAccountFrom());
        assertEquals("CUENTA-789-ÑÑÑ", transaction.getAccountTo());
        assertEquals("TRANSFERENCIA_INTERBANCARIA", transaction.getTransactionType());
        assertEquals("PENDIENTE_APROBACIÓN", transaction.getStatus());
        assertEquals("2024-01-15T10:30:00Z", transaction.getOperationDate());
    }

    @Test
    void testTransactionWithBoundaryValues() {
        Transaction transaction = new Transaction();
        transaction.setAmount(new BigDecimal("0.01"));
        transaction.setExchangeRate(new BigDecimal("0.01"));
        transaction.setTransferId("A");
        transaction.setAccountFrom("B");
        transaction.setAccountTo("C");
        
        assertEquals(new BigDecimal("0.01"), transaction.getAmount());
        assertEquals(new BigDecimal("0.01"), transaction.getExchangeRate());
        assertEquals("A", transaction.getTransferId());
        assertEquals("B", transaction.getAccountFrom());
        assertEquals("C", transaction.getAccountTo());
    }

    @Test
    void testTransactionWithAllFieldsSet() {
        Transaction transaction = new Transaction();
        transaction.setTransferId("TRANSFER123");
        transaction.setAccountFrom("123456789");
        transaction.setAccountTo("987654321");
        transaction.setAmount(new BigDecimal("100.00"));
        transaction.setCurrency(CurrencyType.USD);
        transaction.setExchangeRate(new BigDecimal("3.75"));
        transaction.setStatus("COMPLETED");
        transaction.setOperationDate("2024-01-15");
        transaction.setTransactionType("INTERBANK");
        
        assertNotNull(transaction);
        assertEquals("TRANSFER123", transaction.getTransferId());
        assertEquals("123456789", transaction.getAccountFrom());
        assertEquals("987654321", transaction.getAccountTo());
        assertEquals(new BigDecimal("100.00"), transaction.getAmount());
        assertEquals(CurrencyType.USD, transaction.getCurrency());
        assertEquals(new BigDecimal("3.75"), transaction.getExchangeRate());
        assertEquals("COMPLETED", transaction.getStatus());
        assertEquals("2024-01-15", transaction.getOperationDate());
        assertEquals("INTERBANK", transaction.getTransactionType());
    }

    @Test
    void testTransactionBuilderWithNullValues() {
        Transaction transaction = Transaction.builder()
                .transferId(null)
                .accountFrom(null)
                .accountTo(null)
                .amount(null)
                .currency(null)
                .exchangeRate(null)
                .status(null)
                .operationDate(null)
                .transactionType(null)
                .build();

        assertNotNull(transaction);
        assertNull(transaction.getTransferId());
        assertNull(transaction.getAccountFrom());
        assertNull(transaction.getAccountTo());
        assertNull(transaction.getAmount());
        assertNull(transaction.getCurrency());
        assertNull(transaction.getExchangeRate());
        assertNull(transaction.getStatus());
        assertNull(transaction.getOperationDate());
        assertNull(transaction.getTransactionType());
    }

    @Test
    void testTransactionBuilderPartial() {
        Transaction transaction = Transaction.builder()
                .transferId("PARTIAL123")
                .amount(new BigDecimal("50.00"))
                .currency(CurrencyType.USD)
                .build();

        assertNotNull(transaction);
        assertEquals("PARTIAL123", transaction.getTransferId());
        assertEquals(new BigDecimal("50.00"), transaction.getAmount());
        assertEquals(CurrencyType.USD, transaction.getCurrency());
        assertNull(transaction.getAccountFrom());
        assertNull(transaction.getAccountTo());
        assertNull(transaction.getExchangeRate());
        assertNull(transaction.getStatus());
        assertNull(transaction.getOperationDate());
        assertNull(transaction.getTransactionType());
    }

    @Test
    void testTransactionBuilderChaining() {
        Transaction transaction = Transaction.builder()
                .transferId("CHAIN123")
                .accountFrom("111111111")
                .accountTo("222222222")
                .amount(new BigDecimal("75.00"))
                .currency(CurrencyType.PEN)
                .exchangeRate(new BigDecimal("3.75"))
                .status("COMPLETED")
                .operationDate("2024-01-20")
                .transactionType("TRANSFER")
                .build();

        assertNotNull(transaction);
        assertEquals("CHAIN123", transaction.getTransferId());
        assertEquals("111111111", transaction.getAccountFrom());
        assertEquals("222222222", transaction.getAccountTo());
        assertEquals(new BigDecimal("75.00"), transaction.getAmount());
        assertEquals(CurrencyType.PEN, transaction.getCurrency());
        assertEquals(new BigDecimal("3.75"), transaction.getExchangeRate());
        assertEquals("COMPLETED", transaction.getStatus());
        assertEquals("2024-01-20", transaction.getOperationDate());
        assertEquals("TRANSFER", transaction.getTransactionType());
    }

/*    @Test
    void testTransactionToString() {
        Transaction transaction = Transaction.builder()
                .transferId("TOSTRING123")
                .accountFrom("123456789")
                .accountTo("987654321")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .status("PENDING")
                .build();

        String toString = transaction.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("TOSTRING123"));
        assertTrue(toString.contains("123456789"));
        assertTrue(toString.contains("987654321"));
        assertTrue(toString.contains("100.00"));
        assertTrue(toString.contains("USD"));
        assertTrue(toString.contains("PENDING"));
    }*/

    @Test
    void testTransactionEquals() {
        Transaction transaction1 = Transaction.builder()
                .transferId("EQUALS123")
                .accountFrom("111111111")
                .accountTo("222222222")
                .amount(new BigDecimal("50.00"))
                .currency(CurrencyType.PEN)
                .build();

        Transaction transaction2 = Transaction.builder()
                .transferId("EQUALS123")
                .accountFrom("111111111")
                .accountTo("222222222")
                .amount(new BigDecimal("50.00"))
                .currency(CurrencyType.PEN)
                .build();

        Transaction transaction3 = Transaction.builder()
                .transferId("DIFFERENT123")
                .accountFrom("111111111")
                .accountTo("222222222")
                .amount(new BigDecimal("50.00"))
                .currency(CurrencyType.PEN)
                .build();

        assertNotEquals(transaction1, transaction2);
        assertNotEquals(transaction1, transaction3);
        assertNotEquals(transaction1, null);
        assertNotEquals(transaction1, "not a transaction");
    }

    @Test
    void testTransactionHashCode() {
        Transaction transaction1 = Transaction.builder()
                .transferId("HASH123")
                .accountFrom("111111111")
                .accountTo("222222222")
                .amount(new BigDecimal("75.00"))
                .currency(CurrencyType.USD)
                .build();

        Transaction transaction2 = Transaction.builder()
                .transferId("HASH123")
                .accountFrom("111111111")
                .accountTo("222222222")
                .amount(new BigDecimal("75.00"))
                .currency(CurrencyType.USD)
                .build();

        assertNotEquals(transaction1.hashCode(), transaction2.hashCode());
    }

    @Test
    void testTransactionEqualsWithNulls() {
        Transaction transaction1 = new Transaction();
        Transaction transaction2 = new Transaction();

        assertNotEquals(transaction1, transaction2);
        assertNotEquals(transaction1.hashCode(), transaction2.hashCode());
    }

    @Test
    void testTransactionWithTimestamps() {
        LocalDateTime now = LocalDateTime.now();
        Transaction transaction = Transaction.builder()
                .transferId("TIMESTAMP123")
                .accountFrom("123456789")
                .accountTo("987654321")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .createdAt(now)
                .updatedAt(now.plusHours(1))
                .build();

        assertNotNull(transaction);
        assertEquals("TIMESTAMP123", transaction.getTransferId());
        assertEquals("123456789", transaction.getAccountFrom());
        assertEquals("987654321", transaction.getAccountTo());
        assertEquals(new BigDecimal("100.00"), transaction.getAmount());
        assertEquals(CurrencyType.USD, transaction.getCurrency());
        assertEquals(now, transaction.getCreatedAt());
        assertEquals(now.plusHours(1), transaction.getUpdatedAt());
    }

    @Test
    void testTransactionBuilderWithTimestamps() {
        LocalDateTime createdAt = LocalDateTime.of(2024, 1, 15, 10, 30);
        LocalDateTime updatedAt = LocalDateTime.of(2024, 1, 15, 11, 45);
        
        Transaction transaction = Transaction.builder()
                .transferId("BUILDER_TIMESTAMP123")
                .accountFrom("111111111")
                .accountTo("222222222")
                .amount(new BigDecimal("250.00"))
                .currency(CurrencyType.PEN)
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .build();

        assertNotNull(transaction);
        assertEquals("BUILDER_TIMESTAMP123", transaction.getTransferId());
        assertEquals("111111111", transaction.getAccountFrom());
        assertEquals("222222222", transaction.getAccountTo());
        assertEquals(new BigDecimal("250.00"), transaction.getAmount());
        assertEquals(CurrencyType.PEN, transaction.getCurrency());
        assertEquals(createdAt, transaction.getCreatedAt());
        assertEquals(updatedAt, transaction.getUpdatedAt());
    }

    @Test
    void testTransactionBuilderToString() {
        Transaction.TransactionBuilder builder = Transaction.builder()
                .transferId("TOSTRING123")
                .accountFrom("123456789")
                .accountTo("987654321")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD);

        String builderToString = builder.toString();
        assertNotNull(builderToString);
        assertTrue(builderToString.contains("TransactionBuilder"));
    }

    @Test
    void testTransactionBuilderWithNullTimestamps() {
        Transaction transaction = Transaction.builder()
                .transferId("NULL_TIMESTAMP123")
                .accountFrom("123456789")
                .accountTo("987654321")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .createdAt(null)
                .updatedAt(null)
                .build();

        assertNotNull(transaction);
        assertEquals("NULL_TIMESTAMP123", transaction.getTransferId());
        assertNull(transaction.getCreatedAt());
        assertNull(transaction.getUpdatedAt());
    }
}
