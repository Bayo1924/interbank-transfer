package com.reto.interbank.transfer.transaction.dto.response;

import com.reto.interbank.transfer.transaction.model.CurrencyType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class TransferAccountResponseTest {

    private TransferAccountResponse transferAccountResponse;

    @BeforeEach
    void setUp() {
        transferAccountResponse = TransferAccountResponse.builder()
                .name("John Doe")
                .number("12345678901234")
                .externalNumber("EXT123456")
                .currency(CurrencyType.USD)
                .build();
    }

    @Test
    void testTransferAccountResponseBuilder() {
        assertNotNull(transferAccountResponse);
        assertEquals("John Doe", transferAccountResponse.getName());
        assertEquals("12345678901234", transferAccountResponse.getNumber());
        assertEquals("EXT123456", transferAccountResponse.getExternalNumber());
        assertEquals(CurrencyType.USD, transferAccountResponse.getCurrency());
    }

    @Test
    void testTransferAccountResponseAllArgsConstructor() {
        TransferAccountResponse response = new TransferAccountResponse(
                "Jane Smith",
                "98765432109876",
                "EXT987654",
                CurrencyType.PEN
        );

        assertEquals("Jane Smith", response.getName());
        assertEquals("98765432109876", response.getNumber());
        assertEquals("EXT987654", response.getExternalNumber());
        assertEquals(CurrencyType.PEN, response.getCurrency());
    }

    @Test
    void testTransferAccountResponseNoArgsConstructor() {
        TransferAccountResponse response = new TransferAccountResponse();
        assertNotNull(response);
    }

    @Test
    void testTransferAccountResponseWithNullValues() {
        TransferAccountResponse responseWithNulls = new TransferAccountResponse(
                null,
                null,
                null,
                null
        );

        assertNull(responseWithNulls.getName());
        assertNull(responseWithNulls.getNumber());
        assertNull(responseWithNulls.getExternalNumber());
        assertNull(responseWithNulls.getCurrency());
    }

    @Test
    void testTransferAccountResponseWithDifferentCurrencies() {
        TransferAccountResponse usdAccount = TransferAccountResponse.builder()
                .name("USD Account")
                .number("11111111111111")
                .externalNumber("USD_EXT")
                .currency(CurrencyType.USD)
                .build();

        TransferAccountResponse penAccount = TransferAccountResponse.builder()
                .name("PEN Account")
                .number("22222222222222")
                .externalNumber("PEN_EXT")
                .currency(CurrencyType.PEN)
                .build();

        assertEquals(CurrencyType.USD, usdAccount.getCurrency());
        assertEquals(CurrencyType.PEN, penAccount.getCurrency());
        assertNotEquals(usdAccount.getCurrency(), penAccount.getCurrency());
    }

    @Test
    void testTransferAccountResponseWithDifferentNames() {
        TransferAccountResponse personalAccount = TransferAccountResponse.builder()
                .name("Personal Account")
                .number("11111111111111")
                .externalNumber("PERSONAL_EXT")
                .currency(CurrencyType.USD)
                .build();

        TransferAccountResponse businessAccount = TransferAccountResponse.builder()
                .name("Business Account")
                .number("22222222222222")
                .externalNumber("BUSINESS_EXT")
                .currency(CurrencyType.USD)
                .build();

        assertEquals("Personal Account", personalAccount.getName());
        assertEquals("Business Account", businessAccount.getName());
        assertNotEquals(personalAccount.getName(), businessAccount.getName());
    }

    @Test
    void testTransferAccountResponseWithDifferentNumbers() {
        TransferAccountResponse account14 = TransferAccountResponse.builder()
                .name("14 Digit Account")
                .number("12345678901234")
                .externalNumber("14_EXT")
                .currency(CurrencyType.USD)
                .build();

        TransferAccountResponse account20 = TransferAccountResponse.builder()
                .name("20 Digit Account")
                .number("12345678901234567890")
                .externalNumber("20_EXT")
                .currency(CurrencyType.USD)
                .build();

        assertEquals("12345678901234", account14.getNumber());
        assertEquals("12345678901234567890", account20.getNumber());
        assertNotEquals(account14.getNumber(), account20.getNumber());
        assertEquals(14, account14.getNumber().length());
        assertEquals(20, account20.getNumber().length());
    }

    @Test
    void testTransferAccountResponseWithDifferentExternalNumbers() {
        TransferAccountResponse response1 = TransferAccountResponse.builder()
                .name("Account 1")
                .number("11111111111111")
                .externalNumber("EXT001")
                .currency(CurrencyType.USD)
                .build();

        TransferAccountResponse response2 = TransferAccountResponse.builder()
                .name("Account 2")
                .number("22222222222222")
                .externalNumber("EXT002")
                .currency(CurrencyType.USD)
                .build();

        assertEquals("EXT001", response1.getExternalNumber());
        assertEquals("EXT002", response2.getExternalNumber());
        assertNotEquals(response1.getExternalNumber(), response2.getExternalNumber());
    }

    @Test
    void testTransferAccountResponseEqualsAndHashCode() {
        TransferAccountResponse response1 = TransferAccountResponse.builder()
                .name("Same Name")
                .number("11111111111111")
                .externalNumber("SAME_EXT")
                .currency(CurrencyType.USD)
                .build();

        TransferAccountResponse response2 = TransferAccountResponse.builder()
                .name("Same Name")
                .number("11111111111111")
                .externalNumber("SAME_EXT")
                .currency(CurrencyType.USD)
                .build();

        TransferAccountResponse response3 = TransferAccountResponse.builder()
                .name("Different Name")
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
    void testTransferAccountResponseToString() {
        String toString = transferAccountResponse.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("TransferAccountResponse"));
    }
}
