package com.reto.interbank.transfer.account.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AccountNumberHelperTest {

    private AccountNumberHelper accountNumberHelper;

    @BeforeEach
    void setUp() {
        accountNumberHelper = new AccountNumberHelper();
    }

    @Test
    @DisplayName("Generate account number should return 14 digit number starting with 1-3")
    void generateAccountNumberShouldReturn14DigitNumberStartingWith1to3() {
        String accountNumber = accountNumberHelper.generateAccountNumber();

        assertThat(accountNumber).hasSize(14);
        assertThat(accountNumber.charAt(0)).isIn('1', '2', '3');
        assertThat(accountNumber).matches("^[1-3]\\d{13}$");
    }

    @Test
    @DisplayName("Generate external account number for USD should return correct format")
    void generateExternalAccountNumberForUSDShouldReturnCorrectFormat() {
        String accountNumber = "12345678901234";
        Long bankId = 1L;
        String currency = "USD";

        String externalNumber = accountNumberHelper.generateExternalAccountNumber(accountNumber, bankId, currency);

        assertThat(externalNumber).isEqualTo("00112345678901234001");
        assertThat(externalNumber).hasSize(20);
        assertThat(externalNumber).startsWith("001");
        assertThat(externalNumber).endsWith("001");
    }

    @Test
    @DisplayName("Generate external account number for PEN should return correct format")
    void generateExternalAccountNumberForPENShouldReturnCorrectFormat() {
        String accountNumber = "98765432109876";
        Long bankId = 2L;
        String currency = "PEN";

        String externalNumber = accountNumberHelper.generateExternalAccountNumber(accountNumber, bankId, currency);

        assertThat(externalNumber).isEqualTo("00298765432109876002");
        assertThat(externalNumber).hasSize(20);
        assertThat(externalNumber).startsWith("002");
        assertThat(externalNumber).endsWith("002");
    }

    @Test
    @DisplayName("Generate external account number with 3 digit bank ID should work")
    void generateExternalAccountNumberWith3DigitBankId_shouldWork() {
        String accountNumber = "11111111111111";
        Long bankId = 999L;
        String currency = "USD";

        String externalNumber = accountNumberHelper.generateExternalAccountNumber(accountNumber, bankId, currency);

        assertThat(externalNumber).isEqualTo("99911111111111111001");
        assertThat(externalNumber).hasSize(20);
        assertThat(externalNumber).startsWith("999");
    }
}
