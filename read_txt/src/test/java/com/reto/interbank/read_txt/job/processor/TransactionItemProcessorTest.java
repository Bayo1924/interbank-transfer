package com.reto.interbank.read_txt.job.processor;

import com.reto.interbank.read_txt.job.model.*;
import com.reto.interbank.read_txt.service.feign.TransactionClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionItemProcessorTest {

    @Mock
    private TransactionClient transactionClient;

    @InjectMocks
    private TransactionItemProcessor processor;

    private Transaction transaction;

    @BeforeEach
    void setUp() {
        transaction = Transaction.builder()
                .transferId("TXN001")
                .amount(new java.math.BigDecimal("100.50"))
                .currency("USD")
                .build();
    }

    @Test
    void process_WhenResponseIsSuccessful_ShouldReturnSuccessResult() throws Exception {
        // Given
        TransferDetailResponse responseBody = TransferDetailResponse.builder()
                .transferId("TXN001")
                .status("SUCCESSFUL")
                .build();
        
        ResponseEntity<TransferDetailResponse> response = new ResponseEntity<>(responseBody, HttpStatus.OK);
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenReturn(response);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("00", result.getCode());
        assertEquals("PROCESSED", result.getMessage());
        verify(transactionClient).generateTransferBatch(any(TransactionBatchRequest.class));
    }

    @Test
    void process_WhenResponseIsNotSuccessful_ShouldReturnErrorResult() throws Exception {
        // Given
        TransferDetailResponse responseBody = TransferDetailResponse.builder()
                .transferId("TXN001")
                .status("FAILED")
                .build();
        
        ResponseEntity<TransferDetailResponse> response = new ResponseEntity<>(responseBody, HttpStatus.OK);
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenReturn(response);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertEquals("ERROR", result.getMessage());
    }

    @Test
    void process_WhenResponseBodyIsNull_ShouldReturnErrorResult() throws Exception {
        // Given
        ResponseEntity<TransferDetailResponse> response = new ResponseEntity<>(null, HttpStatus.OK);
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenReturn(response);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertEquals("ERROR: No response from service", result.getMessage());
    }

    @Test
    void process_WhenClientThrows422Exception_ShouldReturnCleanErrorMessage() throws Exception {
        // Given
        Exception feignException = new RuntimeException("[422] during [POST] to [http://localhost:8081/api/v1/transaction/batch] validation error");
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenThrow(feignException);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertEquals("ERROR: Error de validación en los datos", result.getMessage());
    }

    @Test
    void process_WhenClientThrows400Exception_ShouldReturnCleanErrorMessage() throws Exception {
        // Given
        Exception feignException = new RuntimeException("[400] during [POST] to [http://localhost:8081/api/v1/transaction/batch] bad request");
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenThrow(feignException);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertEquals("ERROR: Solicitud inválida", result.getMessage());
    }

    @Test
    void process_WhenClientThrows401Exception_ShouldReturnCleanErrorMessage() throws Exception {
        // Given
        Exception feignException = new RuntimeException("[401] during [POST] to [http://localhost:8081/api/v1/transaction/batch] unauthorized");
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenThrow(feignException);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertEquals("ERROR: No autorizado", result.getMessage());
    }

    @Test
    void process_WhenClientThrows403Exception_ShouldReturnCleanErrorMessage() throws Exception {
        // Given
        Exception feignException = new RuntimeException("[403] during [POST] to [http://localhost:8081/api/v1/transaction/batch] forbidden");
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenThrow(feignException);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertEquals("ERROR: Acceso denegado", result.getMessage());
    }

    @Test
    void process_WhenClientThrows404Exception_ShouldReturnCleanErrorMessage() throws Exception {
        // Given
        Exception feignException = new RuntimeException("[404] during [POST] to [http://localhost:8081/api/v1/transaction/batch] not found");
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenThrow(feignException);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertEquals("ERROR: Servicio no encontrado", result.getMessage());
    }

    @Test
    void process_WhenClientThrows500Exception_ShouldReturnCleanErrorMessage() throws Exception {
        // Given
        Exception feignException = new RuntimeException("[500] during [POST] to [http://localhost:8081/api/v1/transaction/batch] internal error");
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenThrow(feignException);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertEquals("ERROR: Error interno del servidor", result.getMessage());
    }

    @Test
    void process_WhenClientThrows503Exception_ShouldReturnCleanErrorMessage() throws Exception {
        // Given
        Exception feignException = new RuntimeException("[503] during [POST] to [http://localhost:8081/api/v1/transaction/batch] service unavailable");
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenThrow(feignException);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertEquals("ERROR: Servicio no disponible", result.getMessage());
    }

    @Test
    void process_WhenClientThrowsUnknownException_ShouldReturnGenericErrorMessage() throws Exception {
        // Given
        Exception feignException = new RuntimeException("[999] during [POST] to [http://localhost:8081/api/v1/transaction/batch] unknown error");
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenThrow(feignException);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertEquals("ERROR: Error en la comunicación con el servicio", result.getMessage());
    }

    @Test
    void process_WhenClientThrowsNonFeignException_ShouldReturnTruncatedMessage() throws Exception {
        // Given
        Exception exception = new RuntimeException("This is a very long error message that should be truncated because it exceeds one hundred characters and we want to make sure it gets properly truncated");
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenThrow(exception);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertTrue(result.getMessage().contains("ERROR: This is a very long error message that should be truncated because it exceeds one hundred"));
        assertTrue(result.getMessage().contains("..."));
    }

    @Test
    void process_WhenClientThrowsExceptionWithNullMessage_ShouldReturnUnknownError() throws Exception {
        // Given
        Exception exception = new RuntimeException((String) null);
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenThrow(exception);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertEquals("ERROR: Error desconocido", result.getMessage());
    }

    @Test
    void process_WhenStatusIsNull_ShouldReturnErrorResult() throws Exception {
        // Given
        TransferDetailResponse responseBody = TransferDetailResponse.builder()
                .transferId("TXN001")
                .status(null)
                .build();
        
        ResponseEntity<TransferDetailResponse> response = new ResponseEntity<>(responseBody, HttpStatus.OK);
        when(transactionClient.generateTransferBatch(any(TransactionBatchRequest.class))).thenReturn(response);

        // When
        TransactionResult result = processor.process(transaction);

        // Then
        assertNotNull(result);
        assertEquals("TXN001", result.getTransferId());
        assertEquals("99", result.getCode());
        assertEquals("ERROR", result.getMessage());
    }
}
