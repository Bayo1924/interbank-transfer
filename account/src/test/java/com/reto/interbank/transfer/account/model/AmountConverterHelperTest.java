package com.reto.interbank.transfer.account.model;

import com.reto.interbank.transfer.account.service.impl.AmountConverterHelper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class AmountConverterHelperTest {

    private final AmountConverterHelper helper = new AmountConverterHelper();

    @Test
    @DisplayName("Get rate for same currency should return 1")
    void getRateSameCurrencyReturnsOne() {
        assertThat(helper.getRate("USD", "USD")).isEqualByComparingTo("1");
    }

    @Test
    @DisplayName("Get rate for different currencies should return conversion rate")
    void getRateDifferentCurrenciesReturnsConversionRate() {
        BigDecimal rate = helper.getRate("USD", "PEN");
        assertThat(rate).isNotNull();
        assertThat(rate).isGreaterThan(BigDecimal.ZERO);
    }

    @Test
    @DisplayName("Convert different currency should round to 2 decimals")
    void convertDifferentCurrencyRoundsToTwoDecimals() {
        BigDecimal result = helper.convert(new BigDecimal("10"), "USD", "PEN");
        assertThat(result.scale()).isEqualTo(2);
    }

    @Test
    @DisplayName("Convert same currency should return same amount")
    void convertSameCurrencyReturnsSameAmount() {
        BigDecimal amount = new BigDecimal("100.50");
        BigDecimal result = helper.convert(amount, "USD", "USD");
        assertThat(result).isEqualByComparingTo(amount);
    }

    @Test
    @DisplayName("Convert with zero amount should return zero")
    void convertWithZeroAmountReturnsZero() {
        BigDecimal result = helper.convert(BigDecimal.ZERO, "USD", "PEN");
        assertThat(result).isEqualByComparingTo("0.00");
    }

    @Test
    @DisplayName("Convert with large amount should work correctly")
    void convertWithLargeAmountShouldWorkCorrectly() {
        BigDecimal amount = new BigDecimal("999999.99");
        BigDecimal result = helper.convert(amount, "USD", "PEN");
        assertThat(result).isNotNull();
        assertThat(result.scale()).isEqualTo(2);
    }

    @Test
    @DisplayName("Convert with small amount should work correctly")
    void convertWithSmallAmountShouldWorkCorrectly() {
        BigDecimal amount = new BigDecimal("0.01");
        BigDecimal result = helper.convert(amount, "USD", "PEN");
        assertThat(result).isNotNull();
        assertThat(result.scale()).isEqualTo(2);
    }

    @Test
    @DisplayName("Get rate for PEN to USD should return inverse rate")
    void getRatePenToUsdReturnsInverseRate() {
        BigDecimal usdToPen = helper.getRate("USD", "PEN");
        BigDecimal penToUsd = helper.getRate("PEN", "USD");
        
        assertThat(usdToPen).isNotNull();
        assertThat(penToUsd).isNotNull();
        assertThat(usdToPen.multiply(penToUsd)).isCloseTo(BigDecimal.ONE, org.assertj.core.data.Offset.offset(new BigDecimal("0.01")));
    }
}