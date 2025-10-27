package com.reto.interbank.transfer.transaction.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MovementTypeTest {

    @Test
    void testMovementTypeValues() {
        MovementType[] values = MovementType.values();
        assertEquals(2, values.length);
        assertEquals(MovementType.DEBIT, values[0]);
        assertEquals(MovementType.CREDIT, values[1]);
    }

    @Test
    void testMovementTypeValueOf() {
        assertEquals(MovementType.DEBIT, MovementType.valueOf("DEBIT"));
        assertEquals(MovementType.CREDIT, MovementType.valueOf("CREDIT"));
    }

    @Test
    void testMovementTypeOrdinal() {
        assertEquals(0, MovementType.DEBIT.ordinal());
        assertEquals(1, MovementType.CREDIT.ordinal());
    }

    @Test
    void testMovementTypeToString() {
        assertEquals("DEBIT", MovementType.DEBIT.toString());
        assertEquals("CREDIT", MovementType.CREDIT.toString());
    }

    @Test
    void testMovementTypeName() {
        assertEquals("DEBIT", MovementType.DEBIT.name());
        assertEquals("CREDIT", MovementType.CREDIT.name());
    }
}
