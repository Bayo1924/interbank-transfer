package com.reto.interbank.read_txt.controller;

import com.reto.interbank.read_txt.job.model.TransactionResult;
import com.reto.interbank.read_txt.service.ITransactionBatchService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionControllerTest {

    @Mock
    private ITransactionBatchService batchService;

    @InjectMocks
    private TransactionController controller;

    private List<TransactionResult> sampleResults;

    @BeforeEach
    void setUp() {
        sampleResults = Arrays.asList(
                TransactionResult.builder()
                        .transferId("TXN001")
                        .code("00")
                        .message("PROCESSED")
                        .build(),
                TransactionResult.builder()
                        .transferId("TXN002")
                        .code("99")
                        .message("ERROR")
                        .build()
        );
    }

    @Test
    void processTransactions_WhenServiceReturnsResults_ShouldReturnOkResponse() throws Exception {
        // Given
        when(batchService.processTransactions()).thenReturn(sampleResults);

        // When
        ResponseEntity<List<TransactionResult>> response = controller.processTransactions();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        assertEquals("TXN001", response.getBody().get(0).getTransferId());
        assertEquals("TXN002", response.getBody().get(1).getTransferId());

        verify(batchService).processTransactions();
    }

    @Test
    void processTransactions_WhenServiceReturnsEmptyResults_ShouldReturnOkResponse() throws Exception {
        // Given
        List<TransactionResult> emptyResults = Collections.emptyList();
        when(batchService.processTransactions()).thenReturn(emptyResults);

        // When
        ResponseEntity<List<TransactionResult>> response = controller.processTransactions();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());

        verify(batchService).processTransactions();
    }

    @Test
    void processTransactions_WhenServiceThrowsException_ShouldReturnInternalServerError() throws Exception {
        // Given
        when(batchService.processTransactions()).thenThrow(new RuntimeException("Service error"));

        // When
        ResponseEntity<List<TransactionResult>> response = controller.processTransactions();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());

        verify(batchService).processTransactions();
    }

    @Test
    void processTransactions_WhenServiceThrowsBatchException_ShouldReturnInternalServerError() throws Exception {
        // Given
        when(batchService.processTransactions()).thenThrow(new RuntimeException("Batch processing error"));

        // When
        ResponseEntity<List<TransactionResult>> response = controller.processTransactions();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());

        verify(batchService).processTransactions();
    }

    @Test
    void retryFailed_WhenServiceReturnsResults_ShouldReturnOkResponse() throws Exception {
        // Given
        List<TransactionResult> retryResults = Collections.singletonList(
                TransactionResult.builder()
                        .transferId("TXN001")
                        .code("00")
                        .message("PROCESSED")
                        .build()
        );
        when(batchService.retryFailedTransactions()).thenReturn(retryResults);

        // When
        ResponseEntity<List<TransactionResult>> response = controller.retryFailed();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("TXN001", response.getBody().get(0).getTransferId());

        verify(batchService).retryFailedTransactions();
    }

    @Test
    void retryFailed_WhenServiceReturnsEmptyResults_ShouldReturnOkResponse() throws Exception {
        // Given
        List<TransactionResult> emptyResults = Collections.emptyList();
        when(batchService.retryFailedTransactions()).thenReturn(emptyResults);

        // When
        ResponseEntity<List<TransactionResult>> response = controller.retryFailed();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());

        verify(batchService).retryFailedTransactions();
    }

    @Test
    void retryFailed_WhenServiceThrowsException_ShouldReturnInternalServerError() throws Exception {
        // Given
        when(batchService.retryFailedTransactions()).thenThrow(new RuntimeException("Retry error"));

        // When
        ResponseEntity<List<TransactionResult>> response = controller.retryFailed();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());

        verify(batchService).retryFailedTransactions();
    }

    @Test
    void retryFailed_WhenServiceThrowsBatchException_ShouldReturnInternalServerError() throws Exception {
        // Given
        when(batchService.retryFailedTransactions()).thenThrow(new RuntimeException("Batch retry error"));

        // When
        ResponseEntity<List<TransactionResult>> response = controller.retryFailed();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNull(response.getBody());

        verify(batchService).retryFailedTransactions();
    }

    @Test
    void processTransactions_ShouldCallServiceOnlyOnce() throws Exception {
        // Given
        when(batchService.processTransactions()).thenReturn(sampleResults);

        // When
        controller.processTransactions();

        // Then
        verify(batchService, times(1)).processTransactions();
    }

    @Test
    void retryFailed_ShouldCallServiceOnlyOnce() throws Exception {
        // Given
        when(batchService.retryFailedTransactions()).thenReturn(sampleResults);

        // When
        controller.retryFailed();

        // Then
        verify(batchService, times(1)).retryFailedTransactions();
    }
}
