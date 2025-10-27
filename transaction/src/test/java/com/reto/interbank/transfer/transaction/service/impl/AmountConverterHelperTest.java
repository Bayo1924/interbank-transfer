package com.reto.interbank.transfer.transaction.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

class AmountConverterHelperTest {

    private AmountConverterHelper amountConverterHelper;

    @BeforeEach
    void setUp() {
        amountConverterHelper = new AmountConverterHelper();
    }

    @Test
    void testGetRateSameCurrency() {
        BigDecimal rateUSD = amountConverterHelper.getRate("USD", "USD");
        BigDecimal ratePEN = amountConverterHelper.getRate("PEN", "PEN");
        
        assertEquals(BigDecimal.ONE, rateUSD);
        assertEquals(BigDecimal.ONE, ratePEN);
    }

    @Test
    void testGetRateUSDToPEN() {
        BigDecimal rate = amountConverterHelper.getRate("USD", "PEN");
        
        assertEquals(new BigDecimal("3.38"), rate);
    }

    @Test
    void testGetRatePENToUSD() {
        BigDecimal rate = amountConverterHelper.getRate("PEN", "USD");

        BigDecimal expectedRate = BigDecimal.ONE.divide(new BigDecimal("3.38"), 6, RoundingMode.HALF_UP);
        assertEquals(expectedRate, rate);
    }

    @Test
    void testGetRateUnsupportedCurrencyPair() {
        assertThrows(IllegalArgumentException.class, () -> {
            amountConverterHelper.getRate("EUR", "USD");
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            amountConverterHelper.getRate("USD", "EUR");
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            amountConverterHelper.getRate("PEN", "EUR");
        });
    }

    @Test
    void testGetRateWithNullCurrencies() {
        assertThrows(NullPointerException.class, () -> {
            amountConverterHelper.getRate(null, "USD");
        });
        
        assertThrows(NullPointerException.class, () -> {
            amountConverterHelper.getRate("USD", null);
        });
        
        assertThrows(NullPointerException.class, () -> {
            amountConverterHelper.getRate(null, null);
        });
    }

    @Test
    void testGetRateWithEmptyCurrencies() {
        assertThrows(IllegalArgumentException.class, () -> {
            amountConverterHelper.getRate("", "USD");
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            amountConverterHelper.getRate("USD", "");
        });
    }

    @Test
    void testConvertSameCurrency() {
        BigDecimal amount = new BigDecimal("100.00");
        BigDecimal convertedAmount = amountConverterHelper.convert(amount, "USD", "USD");
        
        assertEquals(amount, convertedAmount);
    }

    @Test
    void testConvertUSDToPEN() {
        BigDecimal amount = new BigDecimal("100.00");
        BigDecimal convertedAmount = amountConverterHelper.convert(amount, "USD", "PEN");
        
        BigDecimal expectedAmount = amount.multiply(new BigDecimal("3.38")).setScale(2, RoundingMode.HALF_UP);
        assertEquals(expectedAmount, convertedAmount);
        assertEquals(new BigDecimal("338.00"), convertedAmount);
    }

    @Test
    void testConvertPENToUSD() {
        BigDecimal amount = new BigDecimal("338.00");
        BigDecimal convertedAmount = amountConverterHelper.convert(amount, "PEN", "USD");
        
        BigDecimal expectedRate = BigDecimal.ONE.divide(new BigDecimal("3.38"), 6, RoundingMode.HALF_UP);
        BigDecimal expectedAmount = amount.multiply(expectedRate).setScale(2, RoundingMode.HALF_UP);
        assertEquals(expectedAmount, convertedAmount);
    }

    @Test
    void testConvertWithZeroAmount() {
        BigDecimal amount = BigDecimal.ZERO;
        BigDecimal convertedAmount = amountConverterHelper.convert(amount, "USD", "PEN");
        
        assertEquals(BigDecimal.ZERO.setScale(2), convertedAmount);
    }

    @Test
    void testConvertWithNegativeAmount() {
        BigDecimal amount = new BigDecimal("-100.00");
        BigDecimal convertedAmount = amountConverterHelper.convert(amount, "USD", "PEN");
        
        BigDecimal expectedAmount = amount.multiply(new BigDecimal("3.38")).setScale(2, RoundingMode.HALF_UP);
        assertEquals(expectedAmount, convertedAmount);
        assertEquals(new BigDecimal("-338.00"), convertedAmount);
    }

    @Test
    void testConvertWithSmallAmount() {
        BigDecimal amount = new BigDecimal("0.01");
        BigDecimal convertedAmount = amountConverterHelper.convert(amount, "USD", "PEN");
        
        BigDecimal expectedAmount = amount.multiply(new BigDecimal("3.38")).setScale(2, RoundingMode.HALF_UP);
        assertEquals(expectedAmount, convertedAmount);
    }

    @Test
    void testConvertWithLargeAmount() {
        BigDecimal amount = new BigDecimal("999999.99");
        BigDecimal convertedAmount = amountConverterHelper.convert(amount, "USD", "PEN");
        
        BigDecimal expectedAmount = amount.multiply(new BigDecimal("3.38")).setScale(2, RoundingMode.HALF_UP);
        assertEquals(expectedAmount, convertedAmount);
    }

    @Test
    void testConvertWithDecimalPrecision() {
        BigDecimal amount = new BigDecimal("100.123456");
        BigDecimal convertedAmount = amountConverterHelper.convert(amount, "USD", "PEN");

        assertEquals(2, convertedAmount.scale());
    }

    @Test
    void testConvertUnsupportedCurrencyPair() {
        BigDecimal amount = new BigDecimal("100.00");
        
        assertThrows(IllegalArgumentException.class, () -> {
            amountConverterHelper.convert(amount, "EUR", "USD");
        });
    }

    @Test
    void testConvertWithNullAmount() {
        assertThrows(NullPointerException.class, () -> {
            amountConverterHelper.convert(null, "USD", "PEN");
        });
    }

    @Test
    void testConvertWithNullCurrencies() {
        BigDecimal amount = new BigDecimal("100.00");
        
        assertThrows(NullPointerException.class, () -> {
            amountConverterHelper.convert(amount, null, "PEN");
        });
        
        assertThrows(NullPointerException.class, () -> {
            amountConverterHelper.convert(amount, "USD", null);
        });
    }

    @Test
    void testConvertRoundTrip() {
        BigDecimal originalAmount = new BigDecimal("100.00");
        BigDecimal convertedToPEN = amountConverterHelper.convert(originalAmount, "USD", "PEN");
        BigDecimal convertedBackToUSD = amountConverterHelper.convert(convertedToPEN, "PEN", "USD");

        assertTrue(originalAmount.subtract(convertedBackToUSD).abs().compareTo(new BigDecimal("0.01")) <= 0);
    }

    @Test
    void testConvertWithDifferentScales() {
        BigDecimal amount1 = new BigDecimal("100.0");
        BigDecimal amount2 = new BigDecimal("100.00");
        BigDecimal amount3 = new BigDecimal("100.000");
        
        BigDecimal converted1 = amountConverterHelper.convert(amount1, "USD", "PEN");
        BigDecimal converted2 = amountConverterHelper.convert(amount2, "USD", "PEN");
        BigDecimal converted3 = amountConverterHelper.convert(amount3, "USD", "PEN");

        assertEquals(converted1, converted2);
        assertEquals(converted2, converted3);
    }

    @Test
    void testConvertWithVerySmallAmount() {
        BigDecimal amount = new BigDecimal("0.001");
        BigDecimal convertedAmount = amountConverterHelper.convert(amount, "USD", "PEN");

        assertEquals(2, convertedAmount.scale());
        assertTrue(convertedAmount.compareTo(BigDecimal.ZERO) >= 0);
    }

    @Test
    void testConvertWithVeryLargeAmount() {
        BigDecimal amount = new BigDecimal("999999999.99");
        BigDecimal convertedAmount = amountConverterHelper.convert(amount, "USD", "PEN");
        
        BigDecimal expectedAmount = amount.multiply(new BigDecimal("3.38")).setScale(2, RoundingMode.HALF_UP);
        assertEquals(expectedAmount, convertedAmount);
    }



    @Test
    void testConvertWithMaxDecimalPlaces() {
        BigDecimal amount = new BigDecimal("999999.999");
        BigDecimal convertedAmount = amountConverterHelper.convert(amount, "PEN", "USD");
        
        assertNotNull(convertedAmount);
        assertTrue(convertedAmount.compareTo(BigDecimal.ZERO) > 0);
    }

    @Test
    void testConvertWithExtremeValues() {
        BigDecimal verySmallAmount = new BigDecimal("0.00000001");
        BigDecimal veryLargeAmount = new BigDecimal("999999999999.99");
        
        BigDecimal convertedSmall = amountConverterHelper.convert(verySmallAmount, "USD", "PEN");
        BigDecimal convertedLarge = amountConverterHelper.convert(veryLargeAmount, "USD", "PEN");
        
        assertNotNull(convertedSmall);
        assertNotNull(convertedLarge);
        assertTrue(convertedSmall.compareTo(BigDecimal.ZERO) >= 0);
        assertTrue(convertedLarge.compareTo(BigDecimal.ZERO) > 0);
    }

    @Test
    void testConvertWithPrecisionLoss() {
        BigDecimal amount = new BigDecimal("0.001");
        BigDecimal convertedAmount = amountConverterHelper.convert(amount, "USD", "PEN");
        
        assertNotNull(convertedAmount);
        assertEquals(2, convertedAmount.scale());
        assertTrue(convertedAmount.compareTo(BigDecimal.ZERO) >= 0);
    }

    @Test
    void testConvertWithRounding() {
        BigDecimal amount1 = new BigDecimal("0.004");
        BigDecimal amount2 = new BigDecimal("0.005");
        BigDecimal amount3 = new BigDecimal("0.006");
        
        BigDecimal converted1 = amountConverterHelper.convert(amount1, "USD", "PEN");
        BigDecimal converted2 = amountConverterHelper.convert(amount2, "USD", "PEN");
        BigDecimal converted3 = amountConverterHelper.convert(amount3, "USD", "PEN");
        
        assertNotNull(converted1);
        assertNotNull(converted2);
        assertNotNull(converted3);
        assertEquals(2, converted1.scale());
        assertEquals(2, converted2.scale());
        assertEquals(2, converted3.scale());
    }

    @Test
    void testConvertWithSpecialCharacters() {
        BigDecimal amount = new BigDecimal("100.00");
        
        assertThrows(Exception.class, () -> {
            amountConverterHelper.convert(amount, "USD$", "PEN");
        });
        
        assertThrows(Exception.class, () -> {
            amountConverterHelper.convert(amount, "USD", "PEN@");
        });
    }

    @Test
    void testConvertWithBoundaryValues() {
        BigDecimal amount1 = new BigDecimal("0.01");
        BigDecimal amount2 = new BigDecimal("999999.99");
        
        BigDecimal converted1 = amountConverterHelper.convert(amount1, "USD", "PEN");
        BigDecimal converted2 = amountConverterHelper.convert(amount2, "PEN", "USD");
        
        assertNotNull(converted1);
        assertNotNull(converted2);
        assertTrue(converted1.compareTo(BigDecimal.ZERO) > 0);
        assertTrue(converted2.compareTo(BigDecimal.ZERO) > 0);
    }

}
