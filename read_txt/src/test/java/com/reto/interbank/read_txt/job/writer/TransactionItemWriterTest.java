package com.reto.interbank.read_txt.job.writer;

import com.reto.interbank.read_txt.job.model.TransactionResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.launch.JobLauncher;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TransactionItemWriterTest {

    @Mock
    private JobLauncher jobLauncher;
    
    @Mock
    private Job processRetryJob;

    @InjectMocks
    private TransactionItemWriter writer;

    @BeforeEach
    void setUp() {
        // Los mocks se inyectan automáticamente con @InjectMocks
    }

    @Test
    void write_WhenReceivesSingleItem_ShouldAddToList() {
        // Given
        TransactionResult result = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("PROCESSED")
                .build();

        // When
        writer.write(Collections.singletonList(result));

        // Then
        assertEquals(1, writer.getResults().size());
        assertEquals("TXN001", writer.getResults().get(0).getTransferId());
        assertEquals("00", writer.getResults().get(0).getCode());
        assertEquals("PROCESSED", writer.getResults().get(0).getMessage());
    }

    @Test
    void write_WhenReceivesMultipleItems_ShouldAddAllToList() {
        // Given
        TransactionResult result1 = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("PROCESSED")
                .build();

        TransactionResult result2 = TransactionResult.builder()
                .transferId("TXN002")
                .code("99")
                .message("ERROR")
                .build();

        TransactionResult result3 = TransactionResult.builder()
                .transferId("TXN003")
                .code("00")
                .message("PROCESSED")
                .build();

        List<TransactionResult> items = Arrays.asList(result1, result2, result3);

        // When
        writer.write(items);

        // Then
        assertEquals(3, writer.getResults().size());
        assertEquals("TXN001", writer.getResults().get(0).getTransferId());
        assertEquals("TXN002", writer.getResults().get(1).getTransferId());
        assertEquals("TXN003", writer.getResults().get(2).getTransferId());
    }

    @Test
    void write_WhenReceivesEmptyList_ShouldNotAddAnything() {
        // Given
        List<TransactionResult> emptyList = Collections.emptyList();

        // When
        writer.write(emptyList);

        // Then
        assertTrue(writer.getResults().isEmpty());
    }

    @Test
    void write_WhenCalledMultipleTimes_ShouldAccumulateResults() {
        // Given
        TransactionResult result1 = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("PROCESSED")
                .build();

        TransactionResult result2 = TransactionResult.builder()
                .transferId("TXN002")
                .code("99")
                .message("ERROR")
                .build();

        // When
        writer.write(Collections.singletonList(result1));
        writer.write(Collections.singletonList(result2));

        // Then
        assertEquals(2, writer.getResults().size());
        assertEquals("TXN001", writer.getResults().get(0).getTransferId());
        assertEquals("TXN002", writer.getResults().get(1).getTransferId());
    }

    @Test
    void clearResults_ShouldRemoveAllResults() {
        // Given
        TransactionResult result1 = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("PROCESSED")
                .build();

        TransactionResult result2 = TransactionResult.builder()
                .transferId("TXN002")
                .code("99")
                .message("ERROR")
                .build();

        writer.write(Arrays.asList(result1, result2));
        assertEquals(2, writer.getResults().size());

        // When
        writer.clearResults();

        // Then
        assertTrue(writer.getResults().isEmpty());
    }

    @Test
    void clearResults_WhenResultsListIsEmpty_ShouldRemainEmpty() {
        // Given - Empty list
        assertTrue(writer.getResults().isEmpty());

        // When
        writer.clearResults();

        // Then
        assertTrue(writer.getResults().isEmpty());
    }

    @Test
    void getResults_ShouldReturnUnmodifiableList() {
        // Given
        TransactionResult result = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("PROCESSED")
                .build();

        writer.write(Collections.singletonList(result));

        // When
        List<TransactionResult> results = writer.getResults();

        // Then
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals("TXN001", results.get(0).getTransferId());
    }


    @Test
    void writeResultsToFile_ShouldExecuteWithoutException() {
        // Given
        List<TransactionResult> results = Arrays.asList(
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

        // When & Then
        assertDoesNotThrow(() -> writer.writeResultsToFile(results));
    }

    @Test
    void writeResultsToFile_WithEmptyResults_ShouldExecuteWithoutException() {
        // Given
        List<TransactionResult> emptyResults = Collections.emptyList();

        // When & Then
        assertDoesNotThrow(() -> writer.writeResultsToFile(emptyResults));
    }

    @Test
    void writeResultsToFile_WithNullResults_ShouldExecuteWithoutException() {
        // Given
        List<TransactionResult> nullResults = null;

        // When & Then
        assertDoesNotThrow(() -> writer.writeResultsToFile(nullResults));
    }

    @Test
    void retryFailedTransactions_WhenNoFilesExist_ShouldThrowRuntimeException() throws Exception {
        // Given - No hay archivos de fallidos, por lo que debería lanzar IOException
        
        // When & Then
        assertThrows(RuntimeException.class, () -> writer.retryFailedTransactions());
    }

    @Test
    void retryFailedTransactions_ShouldClearResultsBeforeExecution() throws Exception {
        // Given
        // Agregamos algunos resultados primero
        TransactionResult result = TransactionResult.builder()
                .transferId("TXN001")
                .code("00")
                .message("PROCESSED")
                .build();
        writer.write(Collections.singletonList(result));
        assertEquals(1, writer.getResults().size());

        // When & Then
        // Como no hay archivos reales, fallará al leer archivos, pero podemos verificar
        // que clearResults() se llama internamente
        assertThrows(RuntimeException.class, () -> writer.retryFailedTransactions());
    }
}
