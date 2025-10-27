package com.reto.interbank.read_txt.job.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransferAccountResponseTest {

    @Test
    void noArgsConstructor_ShouldCreateEmptyTransferAccountResponse() {
        // When
        TransferAccountResponse response = new TransferAccountResponse();

        // Then
        assertNotNull(response);
        assertNull(response.getAccountNumber());
        assertNull(response.getAccountType());
        assertNull(response.getBankCode());
        assertNull(response.getBankName());
    }

    @Test
    void allArgsConstructor_ShouldCreateTransferAccountResponseWithAllFields() {
        // Given
        String accountNumber = "12345678901234567890";
        String accountType = "SAVINGS";
        String bankCode = "001";
        String bankName = "Test Bank";

        // When
        TransferAccountResponse response = new TransferAccountResponse(accountNumber, accountType, bankCode, bankName);

        // Then
        assertNotNull(response);
        assertEquals(accountNumber, response.getAccountNumber());
        assertEquals(accountType, response.getAccountType());
        assertEquals(bankCode, response.getBankCode());
        assertEquals(bankName, response.getBankName());
    }

    @Test
    void builder_ShouldCreateTransferAccountResponseWithAllFields() {
        // When
        TransferAccountResponse response = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();

        // Then
        assertNotNull(response);
        assertEquals("12345678901234567890", response.getAccountNumber());
        assertEquals("SAVINGS", response.getAccountType());
        assertEquals("001", response.getBankCode());
        assertEquals("Test Bank", response.getBankName());
    }

    @Test
    void builder_ShouldCreateTransferAccountResponseWithNullValues() {
        // When
        TransferAccountResponse response = TransferAccountResponse.builder()
                .accountNumber(null)
                .accountType(null)
                .bankCode(null)
                .bankName(null)
                .build();

        // Then
        assertNotNull(response);
        assertNull(response.getAccountNumber());
        assertNull(response.getAccountType());
        assertNull(response.getBankCode());
        assertNull(response.getBankName());
    }

    @Test
    void builder_ShouldCreateTransferAccountResponseWithPartialFields() {
        // When
        TransferAccountResponse response = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("CHECKING")
                .build();

        // Then
        assertNotNull(response);
        assertEquals("12345678901234567890", response.getAccountNumber());
        assertEquals("CHECKING", response.getAccountType());
        assertNull(response.getBankCode());
        assertNull(response.getBankName());
    }

    @Test
    void setters_ShouldSetAllFields() {
        // Given
        TransferAccountResponse response = new TransferAccountResponse();
        String accountNumber = "09876543210987654321";
        String accountType = "CHECKING";
        String bankCode = "002";
        String bankName = "Test Bank 2";

        // When
        response.setAccountNumber(accountNumber);
        response.setAccountType(accountType);
        response.setBankCode(bankCode);
        response.setBankName(bankName);

        // Then
        assertEquals(accountNumber, response.getAccountNumber());
        assertEquals(accountType, response.getAccountType());
        assertEquals(bankCode, response.getBankCode());
        assertEquals(bankName, response.getBankName());
    }

    @Test
    void toString_ShouldReturnStringRepresentation() {
        // Given
        TransferAccountResponse response = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();

        // When
        String result = response.toString();

        // Then
        assertNotNull(result);
        assertTrue(result.length() > 0);
    }

    @Test
    void equals_ShouldReturnTrueForSameValues() {
        // Given
        TransferAccountResponse response1 = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();

        TransferAccountResponse response2 = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();

        // When & Then
        assertEquals(response1, response2);
        assertTrue(response1.equals(response2));
    }

    @Test
    void equals_ShouldReturnFalseForDifferentValues() {
        // Given
        TransferAccountResponse response1 = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();

        TransferAccountResponse response2 = TransferAccountResponse.builder()
                .accountNumber("09876543210987654321")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();

        // When & Then
        assertNotEquals(response1, response2);
        assertFalse(response1.equals(response2));
    }

    @Test
    void equals_ShouldReturnFalseForNull() {
        // Given
        TransferAccountResponse response = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .build();

        // When & Then
        assertFalse(response.equals(null));
    }

    @Test
    void equals_ShouldReturnTrueForSameInstance() {
        // Given
        TransferAccountResponse response = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .build();

        // When & Then
        assertTrue(response.equals(response));
    }

    @Test
    void equals_ShouldReturnFalseForDifferentClass() {
        // Given
        TransferAccountResponse response = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .build();

        String differentObject = "Not a TransferAccountResponse";

        // When & Then
        assertFalse(response.equals(differentObject));
    }

    @Test
    void hashCode_ShouldReturnSameHashForSameValues() {
        // Given
        TransferAccountResponse response1 = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();

        TransferAccountResponse response2 = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();

        // When & Then
        assertEquals(response1.hashCode(), response2.hashCode());
    }

    @Test
    void hashCode_ShouldReturnDifferentHashForDifferentValues() {
        // Given
        TransferAccountResponse response1 = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();

        TransferAccountResponse response2 = TransferAccountResponse.builder()
                .accountNumber("09876543210987654321")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();

        // When & Then
        assertNotEquals(response1.hashCode(), response2.hashCode());
    }

    @Test
    void hashCode_ShouldBeConsistent() {
        // Given
        TransferAccountResponse response = TransferAccountResponse.builder()
                .accountNumber("12345678901234567890")
                .accountType("SAVINGS")
                .bankCode("001")
                .bankName("Test Bank")
                .build();

        // When
        int hash1 = response.hashCode();
        int hash2 = response.hashCode();

        // Then
        assertEquals(hash1, hash2);
    }
}