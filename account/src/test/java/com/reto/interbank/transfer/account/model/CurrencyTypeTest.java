package com.reto.interbank.transfer.account.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CurrencyTypeTest {

    @Test
    @DisplayName("CurrencyType should have USD and PEN values")
    void currencyTypeShouldHaveUsdAndPenValues() {
        assertThat(CurrencyType.values()).containsExactly(CurrencyType.USD, CurrencyType.PEN);
    }

    @Test
    @DisplayName("ValueOf should return correct enum for USD")
    void valueOfShouldReturnCorrectEnumForUsd() {
        CurrencyType currency = CurrencyType.valueOf("USD");

        assertThat(currency).isEqualTo(CurrencyType.USD);
    }

    @Test
    @DisplayName("ValueOf should return correct enum for PEN")
    void valueOfShouldReturnCorrectEnumForPen() {
        CurrencyType currency = CurrencyType.valueOf("PEN");

        assertThat(currency).isEqualTo(CurrencyType.PEN);
    }

    @Test
    @DisplayName("Name should return correct string for USD")
    void nameShouldReturnCorrectStringForUsd() {
        String name = CurrencyType.USD.name();

        assertThat(name).isEqualTo("USD");
    }

    @Test
    @DisplayName("Name should return correct string for PEN")
    void nameShouldReturnCorrectStringForPen() {
        String name = CurrencyType.PEN.name();

        assertThat(name).isEqualTo("PEN");
    }

    @Test
    @DisplayName("Ordinal should return correct index for USD")
    void ordinalShouldReturnCorrectIndexForUsd() {
        int ordinal = CurrencyType.USD.ordinal();

        assertThat(ordinal).isEqualTo(0);
    }

    @Test
    @DisplayName("Ordinal should return correct index for PEN")
    void ordinalShouldReturnCorrectIndexForPen() {
        int ordinal = CurrencyType.PEN.ordinal();

        assertThat(ordinal).isEqualTo(1);
    }
}
