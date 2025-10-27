package com.reto.interbank.transfer.transaction.dto.response;

import com.reto.interbank.transfer.transaction.model.CurrencyType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

class AccountResponseTest {

    private AccountResponse accountResponse;

    @BeforeEach
    void setUp() {
        accountResponse = AccountResponse.builder()
                .id("ACC123")
                .name("John Doe")
                .balance(new BigDecimal("1000.50"))
                .number("12345678901234")
                .externalNumber("EXT123456")
                .currency(CurrencyType.USD)
                .build();
    }

    @Test
    void testAccountResponseBuilder() {
        assertNotNull(accountResponse);
        assertEquals("ACC123", accountResponse.getId());
        assertEquals("John Doe", accountResponse.getName());
        assertEquals(new BigDecimal("1000.50"), accountResponse.getBalance());
        assertEquals("12345678901234", accountResponse.getNumber());
        assertEquals("EXT123456", accountResponse.getExternalNumber());
        assertEquals(CurrencyType.USD, accountResponse.getCurrency());
    }

    @Test
    void testAccountResponseAllArgsConstructor() {
        AccountResponse response = new AccountResponse(
                "ACC456",
                "Jane Smith",
                new BigDecimal("2000.75"),
                "98765432109876",
                "EXT987654",
                CurrencyType.PEN
        );

        assertEquals("ACC456", response.getId());
        assertEquals("Jane Smith", response.getName());
        assertEquals(new BigDecimal("2000.75"), response.getBalance());
        assertEquals("98765432109876", response.getNumber());
        assertEquals("EXT987654", response.getExternalNumber());
        assertEquals(CurrencyType.PEN, response.getCurrency());
    }

    @Test
    void testAccountResponseSetters() {
        AccountResponse newResponse = AccountResponse.builder()
                .id("NEW_ACC")
                .name("New Name")
                .balance(new BigDecimal("3000.00"))
                .number("11111111111111")
                .externalNumber("NEW_EXT")
                .currency(CurrencyType.PEN)
                .build();

        assertEquals("NEW_ACC", newResponse.getId());
        assertEquals("New Name", newResponse.getName());
        assertEquals(new BigDecimal("3000.00"), newResponse.getBalance());
        assertEquals("11111111111111", newResponse.getNumber());
        assertEquals("NEW_EXT", newResponse.getExternalNumber());
        assertEquals(CurrencyType.PEN, newResponse.getCurrency());
    }

    @Test
    void testAccountResponseWithNullValues() {
        AccountResponse responseWithNulls = AccountResponse.builder()
                .id(null)
                .name(null)
                .balance(null)
                .number(null)
                .externalNumber(null)
                .currency(null)
                .build();

        assertNull(responseWithNulls.getId());
        assertNull(responseWithNulls.getName());
        assertNull(responseWithNulls.getBalance());
        assertNull(responseWithNulls.getNumber());
        assertNull(responseWithNulls.getExternalNumber());
        assertNull(responseWithNulls.getCurrency());
    }

    @Test
    void testAccountResponseWithDifferentCurrencies() {
        AccountResponse usdAccount = AccountResponse.builder()
                .id("USD_ACC")
                .name("USD Account")
                .balance(new BigDecimal("100.00"))
                .number("11111111111111")
                .externalNumber("USD_EXT")
                .currency(CurrencyType.USD)
                .build();

        AccountResponse penAccount = AccountResponse.builder()
                .id("PEN_ACC")
                .name("PEN Account")
                .balance(new BigDecimal("100.00"))
                .number("22222222222222")
                .externalNumber("PEN_EXT")
                .currency(CurrencyType.PEN)
                .build();

        assertEquals(CurrencyType.USD, usdAccount.getCurrency());
        assertEquals(CurrencyType.PEN, penAccount.getCurrency());
        assertNotEquals(usdAccount.getCurrency(), penAccount.getCurrency());
    }

    @Test
    void testAccountResponseWithDifferentBalances() {
        AccountResponse zeroBalance = AccountResponse.builder()
                .id("ZERO_ACC")
                .name("Zero Balance Account")
                .balance(BigDecimal.ZERO)
                .number("33333333333333")
                .externalNumber("ZERO_EXT")
                .currency(CurrencyType.USD)
                .build();

        AccountResponse negativeBalance = AccountResponse.builder()
                .id("NEG_ACC")
                .name("Negative Balance Account")
                .balance(new BigDecimal("-100.00"))
                .number("44444444444444")
                .externalNumber("NEG_EXT")
                .currency(CurrencyType.USD)
                .build();

        AccountResponse largeBalance = AccountResponse.builder()
                .id("LARGE_ACC")
                .name("Large Balance Account")
                .balance(new BigDecimal("999999.99"))
                .number("55555555555555")
                .externalNumber("LARGE_EXT")
                .currency(CurrencyType.USD)
                .build();

        assertEquals(BigDecimal.ZERO, zeroBalance.getBalance());
        assertTrue(negativeBalance.getBalance().compareTo(BigDecimal.ZERO) < 0);
        assertTrue(largeBalance.getBalance().compareTo(new BigDecimal("100000")) > 0);
    }

    @Test
    void testAccountResponseEqualsAndHashCode() {
        AccountResponse response1 = AccountResponse.builder()
                .id("SAME_ID")
                .name("Same Name")
                .balance(new BigDecimal("100.00"))
                .number("11111111111111")
                .externalNumber("SAME_EXT")
                .currency(CurrencyType.USD)
                .build();

        AccountResponse response2 = AccountResponse.builder()
                .id("SAME_ID")
                .name("Same Name")
                .balance(new BigDecimal("100.00"))
                .number("11111111111111")
                .externalNumber("SAME_EXT")
                .currency(CurrencyType.USD)
                .build();

        AccountResponse response3 = AccountResponse.builder()
                .id("DIFFERENT_ID")
                .name("Different Name")
                .balance(new BigDecimal("200.00"))
                .number("22222222222222")
                .externalNumber("DIFFERENT_EXT")
                .currency(CurrencyType.PEN)
                .build();

        assertNotEquals(response1, response2);
        assertNotEquals(response1.hashCode(), response2.hashCode());
        assertNotEquals(response1, response3);
        assertNotEquals(response1.hashCode(), response3.hashCode());
    }

    @Test
    void testAccountResponseToString() {
        String toString = accountResponse.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("AccountResponse"));
    }
}
