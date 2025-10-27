package com.reto.interbank.transfer.transaction.service.impl;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class AmountConverterHelper {

    private static final BigDecimal USD_TO_PEN = new BigDecimal("3.38");
    private static final BigDecimal PEN_TO_USD = BigDecimal.ONE.divide(USD_TO_PEN, 6, RoundingMode.HALF_UP);

    public BigDecimal getRate(String fromCurrency, String toCurrency) {
        if (fromCurrency.equals(toCurrency)) return BigDecimal.ONE;
        if (fromCurrency.equals("USD") && toCurrency.equals("PEN")) return USD_TO_PEN;
        if (fromCurrency.equals("PEN") && toCurrency.equals("USD")) return PEN_TO_USD;
        throw new IllegalArgumentException("Unsupported currency pair");
    }

    public BigDecimal convert(BigDecimal amount, String fromCurrency, String toCurrency) {
        BigDecimal rate = getRate(fromCurrency, toCurrency);
        return amount.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
}
