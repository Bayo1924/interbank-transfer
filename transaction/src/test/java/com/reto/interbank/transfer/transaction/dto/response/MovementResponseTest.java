package com.reto.interbank.transfer.transaction.dto.response;

import com.reto.interbank.transfer.transaction.model.MovementType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

class MovementResponseTest {

    private MovementResponse movementResponse;

    @BeforeEach
    void setUp() {
        movementResponse = MovementResponse.builder()
                .amount(new BigDecimal("100.50"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();
    }

    @Test
    void testMovementResponseBuilder() {
        assertNotNull(movementResponse);
        assertEquals(new BigDecimal("100.50"), movementResponse.getAmount());
        assertEquals(MovementType.DEBIT, movementResponse.getType());
        assertEquals("2024-01-15", movementResponse.getOperationDate());
    }

    @Test
    void testMovementResponseAllArgsConstructor() {
        MovementResponse response = new MovementResponse(
                new BigDecimal("200.75"),
                MovementType.CREDIT,
                "2024-01-16"
        );

        assertEquals(new BigDecimal("200.75"), response.getAmount());
        assertEquals(MovementType.CREDIT, response.getType());
        assertEquals("2024-01-16", response.getOperationDate());
    }

    @Test
    void testMovementResponseNoArgsConstructor() {
        MovementResponse response = new MovementResponse();
        assertNotNull(response);
    }

    @Test
    void testMovementResponseSetters() {
        movementResponse.setAmount(new BigDecimal("300.00"));
        movementResponse.setType(MovementType.CREDIT);
        movementResponse.setOperationDate("2024-01-17");

        assertEquals(new BigDecimal("300.00"), movementResponse.getAmount());
        assertEquals(MovementType.CREDIT, movementResponse.getType());
        assertEquals("2024-01-17", movementResponse.getOperationDate());
    }

    @Test
    void testMovementResponseWithNullValues() {
        MovementResponse responseWithNulls = new MovementResponse();
        responseWithNulls.setAmount(null);
        responseWithNulls.setType(null);
        responseWithNulls.setOperationDate(null);

        assertNull(responseWithNulls.getAmount());
        assertNull(responseWithNulls.getType());
        assertNull(responseWithNulls.getOperationDate());
    }

    @Test
    void testMovementResponseWithDifferentTypes() {
        MovementResponse debitMovement = MovementResponse.builder()
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        MovementResponse creditMovement = MovementResponse.builder()
                .amount(new BigDecimal("200.00"))
                .type(MovementType.CREDIT)
                .operationDate("2024-01-16")
                .build();

        assertEquals(MovementType.DEBIT, debitMovement.getType());
        assertEquals(MovementType.CREDIT, creditMovement.getType());
        assertNotEquals(debitMovement.getType(), creditMovement.getType());
    }

    @Test
    void testMovementResponseWithDifferentAmounts() {
        MovementResponse zeroAmount = MovementResponse.builder()
                .amount(BigDecimal.ZERO)
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        MovementResponse negativeAmount = MovementResponse.builder()
                .amount(new BigDecimal("-50.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        MovementResponse largeAmount = MovementResponse.builder()
                .amount(new BigDecimal("999999.99"))
                .type(MovementType.CREDIT)
                .operationDate("2024-01-15")
                .build();

        assertEquals(BigDecimal.ZERO, zeroAmount.getAmount());
        assertTrue(negativeAmount.getAmount().compareTo(BigDecimal.ZERO) < 0);
        assertTrue(largeAmount.getAmount().compareTo(new BigDecimal("100000")) > 0);
    }

    @Test
    void testMovementResponseWithDifferentDates() {
        MovementResponse response1 = MovementResponse.builder()
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        MovementResponse response2 = MovementResponse.builder()
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-12-31")
                .build();

        assertEquals("2024-01-15", response1.getOperationDate());
        assertEquals("2024-12-31", response2.getOperationDate());
        assertNotEquals(response1.getOperationDate(), response2.getOperationDate());
    }

    @Test
    void testMovementResponseEqualsAndHashCode() {
        MovementResponse response1 = MovementResponse.builder()
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        MovementResponse response2 = MovementResponse.builder()
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        MovementResponse response3 = MovementResponse.builder()
                .amount(new BigDecimal("200.00"))
                .type(MovementType.CREDIT)
                .operationDate("2024-01-16")
                .build();

        assertNotEquals(response1, response2);
        assertNotEquals(response1.hashCode(), response2.hashCode());
        assertNotEquals(response1, response3);
        assertNotEquals(response1.hashCode(), response3.hashCode());
    }

    @Test
    void testMovementResponseToString() {
        String toString = movementResponse.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("MovementResponse"));
    }
}
