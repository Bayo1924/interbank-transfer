package com.reto.interbank.read_txt.service.impl;

import com.reto.interbank.read_txt.job.model.TransactionResult;
import com.reto.interbank.read_txt.job.writer.TransactionItemWriter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionBatchServiceTest {

    @Mock
    private JobLauncher jobLauncher;

    @Mock
    private Job processTransactionJob;

    @Mock
    private TransactionItemWriter writer;

    @InjectMocks
    private TransactionBatchService service;

    @BeforeEach
    void setUp() throws Exception {
        // Setup mock behavior for successful job execution
        // Removed unnecessary stubbing to avoid UnnecessaryStubbingException
    }

    @Test
    void processTransactions_ShouldExecuteJobAndReturnResults() throws Exception {
        // Given
        List<TransactionResult> expectedResults = Arrays.asList(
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

        when(writer.getResults()).thenReturn(expectedResults);

        // When
        List<TransactionResult> results = service.processTransactions();

        // Then
        assertNotNull(results);
        assertEquals(2, results.size());
        assertEquals("TXN001", results.get(0).getTransferId());
        assertEquals("TXN002", results.get(1).getTransferId());

        verify(writer).clearResults();
        verify(jobLauncher).run(eq(processTransactionJob), any(JobParameters.class));
        verify(writer).getResults();
    }

    @Test
    void processTransactions_WhenJobThrowsException_ShouldPropagateException() throws Exception {
        // Given
        when(jobLauncher.run(any(Job.class), any(JobParameters.class)))
                .thenThrow(new RuntimeException("Job execution failed"));

        // When & Then
        assertThrows(RuntimeException.class, () -> service.processTransactions());
        
        verify(writer).clearResults();
        verify(jobLauncher).run(eq(processTransactionJob), any(JobParameters.class));
    }

    @Test
    void writeResultsToFile_ShouldDelegateToWriter() {
        // Given
        List<TransactionResult> results = Arrays.asList(
                TransactionResult.builder()
                        .transferId("TXN001")
                        .code("00")
                        .message("PROCESSED")
                        .build()
        );

        // When
        service.writeResultsToFile(results);

        // Then
        verify(writer).writeResultsToFile(results);
    }

    @Test
    void writeResultsToFile_WithEmptyResults_ShouldDelegateToWriter() {
        // Given
        List<TransactionResult> emptyResults = Collections.emptyList();

        // When
        service.writeResultsToFile(emptyResults);

        // Then
        verify(writer).writeResultsToFile(emptyResults);
    }

    @Test
    void writeResultsToFile_WithNullResults_ShouldDelegateToWriter() {
        // Given
        List<TransactionResult> nullResults = null;

        // When
        service.writeResultsToFile(nullResults);

        // Then
        verify(writer).writeResultsToFile(nullResults);
    }

    @Test
    void retryFailedTransactions_ShouldDelegateToWriter() throws Exception {
        // Given
        List<TransactionResult> expectedResults = Arrays.asList(
                TransactionResult.builder()
                        .transferId("TXN001")
                        .code("00")
                        .message("RETRY_SUCCESS")
                        .build()
        );
        
        when(writer.retryFailedTransactions()).thenReturn(expectedResults);

        // When
        List<TransactionResult> results = service.retryFailedTransactions();

        // Then
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals("TXN001", results.get(0).getTransferId());
        verify(writer).retryFailedTransactions();
    }

    @Test
    void retryFailedTransactions_WhenWriterThrowsException_ShouldPropagateException() throws Exception {
        // Given
        when(writer.retryFailedTransactions())
                .thenThrow(new RuntimeException("Writer failed"));

        // When & Then
        assertThrows(RuntimeException.class, () -> service.retryFailedTransactions());
        verify(writer).retryFailedTransactions();
    }

    @Test
    void retryFailedTransactions_WhenWriterThrowsJobException_ShouldPropagateException() throws Exception {
        // Given
        when(writer.retryFailedTransactions())
                .thenThrow(new JobExecutionAlreadyRunningException("Job already running"));

        // When & Then
        assertThrows(JobExecutionAlreadyRunningException.class, () -> service.retryFailedTransactions());
        verify(writer).retryFailedTransactions();
    }

    @Test
    void processTransactions_ShouldClearWriterBeforeExecution() throws Exception {
        // Given
        List<TransactionResult> results = Collections.singletonList(
                TransactionResult.builder()
                        .transferId("TXN001")
                        .code("00")
                        .message("PROCESSED")
                        .build()
        );

        when(writer.getResults()).thenReturn(results);

        // When
        service.processTransactions();

        // Then
        verify(writer).clearResults();
        verify(jobLauncher).run(eq(processTransactionJob), any(JobParameters.class));
    }

}
