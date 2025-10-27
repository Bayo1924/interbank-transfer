package com.reto.interbank.read_txt.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ITransactionBatchServiceTest {

    @Test
    void interface_ShouldBeProperlyDefined() {
        // This test verifies that the ITransactionBatchService interface is properly defined
        assertTrue(ITransactionBatchService.class.isInterface());
    }

    @Test
    void processTransactions_MethodSignature_ShouldBeCorrect() throws NoSuchMethodException {
        // Given
        Class<ITransactionBatchService> serviceClass = ITransactionBatchService.class;
        
        // When
        var method = serviceClass.getMethod("processTransactions");
        
        // Then
        assertNotNull(method);
        assertEquals("processTransactions", method.getName());
        assertEquals(0, method.getParameterCount());
    }

    @Test
    void retryFailedTransactions_MethodSignature_ShouldBeCorrect() throws NoSuchMethodException {
        // Given
        Class<ITransactionBatchService> serviceClass = ITransactionBatchService.class;
        
        // When
        var method = serviceClass.getMethod("retryFailedTransactions");
        
        // Then
        assertNotNull(method);
        assertEquals("retryFailedTransactions", method.getName());
        assertEquals(0, method.getParameterCount());
    }

    @Test
    void writeResultsToFile_MethodSignature_ShouldBeCorrect() throws NoSuchMethodException {
        // Given
        Class<ITransactionBatchService> serviceClass = ITransactionBatchService.class;
        
        // When
        var method = serviceClass.getMethod("writeResultsToFile", List.class);
        
        // Then
        assertNotNull(method);
        assertEquals("writeResultsToFile", method.getName());
        assertEquals(1, method.getParameterCount());
        assertEquals(List.class, method.getParameterTypes()[0]);
    }
}
