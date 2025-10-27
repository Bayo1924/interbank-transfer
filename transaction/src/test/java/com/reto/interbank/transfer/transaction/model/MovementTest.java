package com.reto.interbank.transfer.transaction.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

class MovementTest {

    private Movement movement;

    @BeforeEach
    void setUp() {
        movement = Movement.builder()
                .number("123456789")
                .amount(new BigDecimal("100.50"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();
    }

    @Test
    void testMovementBuilder() {
        assertNotNull(movement);
        assertEquals("123456789", movement.getNumber());
        assertEquals(new BigDecimal("100.50"), movement.getAmount());
        assertEquals(MovementType.DEBIT, movement.getType());
        assertEquals("2024-01-15", movement.getOperationDate());
    }

    @Test
    void testMovementSetters() {
        movement.setNumber("987654321");
        movement.setAmount(new BigDecimal("200.75"));
        movement.setType(MovementType.CREDIT);
        movement.setOperationDate("2024-01-16");

        assertEquals("987654321", movement.getNumber());
        assertEquals(new BigDecimal("200.75"), movement.getAmount());
        assertEquals(MovementType.CREDIT, movement.getType());
        assertEquals("2024-01-16", movement.getOperationDate());
    }


    @Test
    void testMovementAllArgsConstructor() {
        LocalDateTime now = LocalDateTime.now();
        Movement movementWithAllArgs = new Movement(
                "test-id",
                "123456789",
                new BigDecimal("100.00"),
                MovementType.DEBIT,
                "2024-01-15",
                now
        );

        assertEquals("test-id", movementWithAllArgs.getId());
        assertEquals("123456789", movementWithAllArgs.getNumber());
        assertEquals(new BigDecimal("100.00"), movementWithAllArgs.getAmount());
        assertEquals(MovementType.DEBIT, movementWithAllArgs.getType());
        assertEquals("2024-01-15", movementWithAllArgs.getOperationDate());
        assertEquals(now, movementWithAllArgs.getCreationDate());
    }

    @Test
    void testMovementNoArgsConstructor() {
        Movement emptyMovement = new Movement();
        assertNotNull(emptyMovement);
    }

    @Test
    void testMovementEqualsAndHashCode() {
        Movement movement1 = Movement.builder()
                .id("same-id")
                .number("123456789")
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .build();

        Movement movement2 = Movement.builder()
                .id("same-id")
                .number("123456789")
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .build();

        assertNotEquals(movement1, movement2);
        assertNotEquals(movement1.hashCode(), movement2.hashCode());
    }

    @Test
    void testMovementToString() {
        String toString = movement.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("Movement"));
    }

    @Test
    void testMovementWithDifferentTypes() {
        Movement debitMovement = Movement.builder()
                .number("111111111")
                .amount(new BigDecimal("50.00"))
                .type(MovementType.DEBIT)
                .build();

        Movement creditMovement = Movement.builder()
                .number("222222222")
                .amount(new BigDecimal("75.00"))
                .type(MovementType.CREDIT)
                .build();

        assertEquals(MovementType.DEBIT, debitMovement.getType());
        assertEquals(MovementType.CREDIT, creditMovement.getType());
        assertNotEquals(debitMovement.getType(), creditMovement.getType());
    }

    @Test
    void testMovementWithDifferentAmounts() {
        Movement smallAmount = Movement.builder()
                .number("333333333")
                .amount(new BigDecimal("0.01"))
                .type(MovementType.DEBIT)
                .build();

        Movement largeAmount = Movement.builder()
                .number("444444444")
                .amount(new BigDecimal("999999.99"))
                .type(MovementType.CREDIT)
                .build();

        assertEquals(new BigDecimal("0.01"), smallAmount.getAmount());
        assertEquals(new BigDecimal("999999.99"), largeAmount.getAmount());
        assertTrue(smallAmount.getAmount().compareTo(largeAmount.getAmount()) < 0);
    }

    @Test
    void testMovementWithNullFields() {
        Movement movement = new Movement();
        assertNotNull(movement);
        assertNull(movement.getNumber());
        assertNull(movement.getAmount());
        assertNull(movement.getType());
        assertNull(movement.getOperationDate());
    }

    @Test
    void testMovementWithEmptyString() {
        Movement movement = new Movement();
        movement.setNumber("");
        movement.setOperationDate("");
        
        assertEquals("", movement.getNumber());
        assertEquals("", movement.getOperationDate());
    }

    @Test
    void testMovementWithZeroAmount() {
        Movement movement = new Movement();
        movement.setAmount(BigDecimal.ZERO);
        
        assertEquals(BigDecimal.ZERO, movement.getAmount());
    }

    @Test
    void testMovementWithNegativeAmount() {
        Movement movement = new Movement();
        movement.setAmount(new BigDecimal("-50.75"));
        
        assertEquals(new BigDecimal("-50.75"), movement.getAmount());
    }

    @Test
    void testMovementWithMaxValues() {
        Movement movement = new Movement();
        movement.setAmount(new BigDecimal("999999999.99"));
        movement.setNumber("A".repeat(100));
        movement.setOperationDate("2024-12-31T23:59:59.999Z");
        
        assertEquals(new BigDecimal("999999999.99"), movement.getAmount());
        assertEquals("A".repeat(100), movement.getNumber());
        assertEquals("2024-12-31T23:59:59.999Z", movement.getOperationDate());
    }

    @Test
    void testMovementWithSpecialCharacters() {
        Movement movement = new Movement();
        movement.setNumber("MOV-123_ABC@#$");
        movement.setOperationDate("2024-01-15T10:30:00Z");
        
        assertEquals("MOV-123_ABC@#$", movement.getNumber());
        assertEquals("2024-01-15T10:30:00Z", movement.getOperationDate());
    }

    @Test
    void testMovementWithUnicodeCharacters() {
        Movement movement = new Movement();
        movement.setNumber("MOVIMIENTO-123-ÑÑÑ");
        movement.setOperationDate("2024-01-15T10:30:00Z");
        
        assertEquals("MOVIMIENTO-123-ÑÑÑ", movement.getNumber());
        assertEquals("2024-01-15T10:30:00Z", movement.getOperationDate());
    }

    @Test
    void testMovementWithExtremeAmounts() {
        Movement movement1 = new Movement();
        movement1.setAmount(new BigDecimal("0.00000001"));
        
        Movement movement2 = new Movement();
        movement2.setAmount(new BigDecimal("999999999999999.99"));
        
        assertEquals(new BigDecimal("0.00000001"), movement1.getAmount());
        assertEquals(new BigDecimal("999999999999999.99"), movement2.getAmount());
    }

    @Test
    void testMovementWithBoundaryValues() {
        Movement movement = new Movement();
        movement.setAmount(new BigDecimal("0.01"));
        movement.setNumber("A");
        movement.setOperationDate("2024-01-01");
        
        assertEquals(new BigDecimal("0.01"), movement.getAmount());
        assertEquals("A", movement.getNumber());
        assertEquals("2024-01-01", movement.getOperationDate());
    }

    @Test
    void testMovementWithAllFieldsSet() {
        Movement movement = new Movement();
        movement.setNumber("MOV123");
        movement.setAmount(new BigDecimal("50.00"));
        movement.setType(MovementType.CREDIT);
        movement.setOperationDate("2024-01-15");
        
        assertNotNull(movement);
        assertEquals("MOV123", movement.getNumber());
        assertEquals(new BigDecimal("50.00"), movement.getAmount());
        assertEquals(MovementType.CREDIT, movement.getType());
        assertEquals("2024-01-15", movement.getOperationDate());
    }

    @Test
    void testMovementBuilderWithNullValues() {
        Movement movement = Movement.builder()
                .number(null)
                .amount(null)
                .type(null)
                .operationDate(null)
                .build();

        assertNotNull(movement);
        assertNull(movement.getNumber());
        assertNull(movement.getAmount());
        assertNull(movement.getType());
        assertNull(movement.getOperationDate());
    }

    @Test
    void testMovementBuilderPartial() {
        Movement movement = Movement.builder()
                .number("PARTIAL123")
                .amount(new BigDecimal("25.00"))
                .build();

        assertNotNull(movement);
        assertEquals("PARTIAL123", movement.getNumber());
        assertEquals(new BigDecimal("25.00"), movement.getAmount());
        assertNull(movement.getType());
        assertNull(movement.getOperationDate());
    }

    @Test
    void testMovementBuilderChaining() {
        Movement movement = Movement.builder()
                .number("CHAIN123")
                .amount(new BigDecimal("300.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-20")
                .build();

        assertNotNull(movement);
        assertEquals("CHAIN123", movement.getNumber());
        assertEquals(new BigDecimal("300.00"), movement.getAmount());
        assertEquals(MovementType.DEBIT, movement.getType());
        assertEquals("2024-01-20", movement.getOperationDate());
    }

    @Test
    void testMovementBuilderEmpty() {
        Movement movement = Movement.builder().build();

        assertNotNull(movement);
        assertNull(movement.getNumber());
        assertNull(movement.getAmount());
        assertNull(movement.getType());
        assertNull(movement.getOperationDate());
    }

    @Test
    void testMovementEquals() {
        Movement movement1 = Movement.builder()
                .number("EQUALS123")
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        Movement movement2 = Movement.builder()
                .number("EQUALS123")
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        Movement movement3 = Movement.builder()
                .number("DIFFERENT123")
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        assertNotEquals(movement1, movement2);
        assertNotEquals(movement1, movement3);
        assertNotEquals(movement1, null);
        assertNotEquals(movement1, "not a movement");
    }

    @Test
    void testMovementHashCode() {
        Movement movement1 = Movement.builder()
                .number("HASH123")
                .amount(new BigDecimal("150.00"))
                .type(MovementType.CREDIT)
                .operationDate("2024-01-20")
                .build();

        Movement movement2 = Movement.builder()
                .number("HASH123")
                .amount(new BigDecimal("150.00"))
                .type(MovementType.CREDIT)
                .operationDate("2024-01-20")
                .build();

        assertNotEquals(movement1.hashCode(), movement2.hashCode());
    }

    @Test
    void testMovementEqualsWithNulls() {
        Movement movement1 = new Movement();
        Movement movement2 = new Movement();

        assertNotEquals(movement1, movement2);
        assertNotEquals(movement1.hashCode(), movement2.hashCode());
    }

    @Test
    void testMovementWithCreationDate() {
        LocalDateTime creationDate = LocalDateTime.of(2024, 1, 15, 14, 30);
        Movement movement = Movement.builder()
                .number("CREATION123")
                .amount(new BigDecimal("150.00"))
                .type(MovementType.CREDIT)
                .operationDate("2024-01-15")
                .creationDate(creationDate)
                .build();

        assertNotNull(movement);
        assertEquals("CREATION123", movement.getNumber());
        assertEquals(new BigDecimal("150.00"), movement.getAmount());
        assertEquals(MovementType.CREDIT, movement.getType());
        assertEquals("2024-01-15", movement.getOperationDate());
        assertEquals(creationDate, movement.getCreationDate());
    }

    @Test
    void testMovementBuilderWithCreationDate() {
        LocalDateTime creationDate = LocalDateTime.now();
        
        Movement movement = Movement.builder()
                .number("BUILDER_CREATION123")
                .amount(new BigDecimal("300.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-20")
                .creationDate(creationDate)
                .build();

        assertNotNull(movement);
        assertEquals("BUILDER_CREATION123", movement.getNumber());
        assertEquals(new BigDecimal("300.00"), movement.getAmount());
        assertEquals(MovementType.DEBIT, movement.getType());
        assertEquals("2024-01-20", movement.getOperationDate());
        assertEquals(creationDate, movement.getCreationDate());
    }

    @Test
    void testMovementBuilderToString() {
        Movement.MovementBuilder builder = Movement.builder()
                .number("TOSTRING123")
                .amount(new BigDecimal("100.00"))
                .type(MovementType.CREDIT);

        String builderToString = builder.toString();
        assertNotNull(builderToString);
        assertTrue(builderToString.contains("MovementBuilder"));
    }

    @Test
    void testMovementBuilderWithNullCreationDate() {
        Movement movement = Movement.builder()
                .number("NULL_CREATION123")
                .amount(new BigDecimal("100.00"))
                .type(MovementType.CREDIT)
                .operationDate("2024-01-15")
                .creationDate(null)
                .build();

        assertNotNull(movement);
        assertEquals("NULL_CREATION123", movement.getNumber());
        assertNull(movement.getCreationDate());
    }
}
