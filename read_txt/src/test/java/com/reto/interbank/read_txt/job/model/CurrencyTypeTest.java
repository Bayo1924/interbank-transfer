package com.reto.interbank.read_txt.job.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CurrencyTypeTest {

    @Test
    void values_ShouldReturnAllCurrencyTypes() {
        // When
        CurrencyType[] values = CurrencyType.values();

        // Then
        assertNotNull(values);
        assertTrue(values.length > 0);
        
        // Verificar que contiene los valores esperados
        boolean containsUSD = false;
        boolean containsPEN = false;
        
        for (CurrencyType currency : values) {
            if (currency.name().equals("USD")) {
                containsUSD = true;
            }
            if (currency.name().equals("PEN")) {
                containsPEN = true;
            }
        }
        
        assertTrue(containsUSD, "CurrencyType should contain USD");
        assertTrue(containsPEN, "CurrencyType should contain PEN");
    }

    @Test
    void valueOf_ShouldReturnCorrectCurrencyType() {
        // When & Then
        assertEquals(CurrencyType.USD, CurrencyType.valueOf("USD"));
        assertEquals(CurrencyType.PEN, CurrencyType.valueOf("PEN"));
    }

    @Test
    void valueOf_WithInvalidValue_ShouldThrowIllegalArgumentException() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> CurrencyType.valueOf("INVALID"));
    }

    @Test
    void name_ShouldReturnCorrectStringValue() {
        // When & Then
        assertEquals("USD", CurrencyType.USD.name());
        assertEquals("PEN", CurrencyType.PEN.name());
    }

    @Test
    void ordinal_ShouldReturnCorrectPosition() {
        // When & Then
        assertTrue(CurrencyType.USD.ordinal() >= 0);
        assertTrue(CurrencyType.PEN.ordinal() >= 0);
    }
}
