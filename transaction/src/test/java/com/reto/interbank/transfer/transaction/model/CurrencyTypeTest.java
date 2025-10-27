package com.reto.interbank.transfer.transaction.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CurrencyTypeTest {

    @Test
    void testCurrencyTypeValues() {
        CurrencyType[] values = CurrencyType.values();
        assertEquals(2, values.length);
        assertEquals(CurrencyType.USD, values[0]);
        assertEquals(CurrencyType.PEN, values[1]);
    }

    @Test
    void testCurrencyTypeValueOf() {
        assertEquals(CurrencyType.USD, CurrencyType.valueOf("USD"));
        assertEquals(CurrencyType.PEN, CurrencyType.valueOf("PEN"));
    }

    @Test
    void testCurrencyTypeOrdinal() {
        assertEquals(0, CurrencyType.USD.ordinal());
        assertEquals(1, CurrencyType.PEN.ordinal());
    }

    @Test
    void testCurrencyTypeToString() {
        assertEquals("USD", CurrencyType.USD.toString());
        assertEquals("PEN", CurrencyType.PEN.toString());
    }

    @Test
    void testCurrencyTypeName() {
        assertEquals("USD", CurrencyType.USD.name());
        assertEquals("PEN", CurrencyType.PEN.name());
    }
}
