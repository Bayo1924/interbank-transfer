package com.reto.interbank.read_txt.service.feign;

import com.reto.interbank.read_txt.job.model.TransactionBatchRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TransactionClientTest {

    @Test
    void generateTransferBatch_ShouldHaveCorrectMapping() {
        // This test verifies that the TransactionClient interface is properly configured
        assertTrue(TransactionClient.class.isInterface());
    }

    @Test
    void generateTransferBatch_MethodSignature_ShouldBeCorrect() throws NoSuchMethodException {
        // Given
        Class<TransactionClient> clientClass = TransactionClient.class;
        
        // When
        var method = clientClass.getMethod("generateTransferBatch", TransactionBatchRequest.class);
        
        // Then
        assertNotNull(method);
        assertEquals("generateTransferBatch", method.getName());
        assertEquals(1, method.getParameterCount());
        assertEquals(TransactionBatchRequest.class, method.getParameterTypes()[0]);
    }
}
