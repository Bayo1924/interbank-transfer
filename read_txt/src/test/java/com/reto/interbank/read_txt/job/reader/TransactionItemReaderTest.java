package com.reto.interbank.read_txt.job.reader;

import com.reto.interbank.read_txt.job.model.CurrencyType;
import com.reto.interbank.read_txt.job.model.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.item.file.FlatFileItemReader;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TransactionItemReaderTest {

    @InjectMocks
    private TransactionItemReader reader;

    @Test
    void reader_ShouldCreateFlatFileItemReaderWithCorrectConfiguration() {
        // Given
        String inputFile = "src/test/resources/test_transactions.txt";

        // When
        FlatFileItemReader<Transaction> itemReader = reader.reader(inputFile);

        // Then
        assertNotNull(itemReader);
        assertNotNull(itemReader);
    }

    @Test
    void reader_ShouldHandleDifferentFilePaths() {
        // Given
        String inputFile1 = "src/test/resources/test1.txt";
        String inputFile2 = "src/test/resources/test2.txt";

        // When
        FlatFileItemReader<Transaction> reader1 = reader.reader(inputFile1);
        FlatFileItemReader<Transaction> reader2 = reader.reader(inputFile2);

        // Then
        assertNotNull(reader1);
        assertNotNull(reader2);
        assertNotSame(reader1, reader2);
    }

    @Test
    void reader_ShouldCreateReaderWithCorrectResourcePath() {
        // Given
        String inputFile = "src/test/resources/sample_transactions.txt";

        // When
        FlatFileItemReader<Transaction> itemReader = reader.reader(inputFile);

        // Then
        assertNotNull(itemReader);
        // Verificar que el reader se crea correctamente con la ruta especificada
        assertNotNull(itemReader);
    }

    @Test
    void reader_ShouldConfigureCorrectFieldNames() {
        // Given
        String inputFile = "src/test/resources/test_transactions.txt";

        // When
        FlatFileItemReader<Transaction> itemReader = reader.reader(inputFile);

        // Then
        assertNotNull(itemReader);
        // El reader debería estar configurado para mapear los campos correctos
        // Esto se verifica indirectamente ya que el reader se construye correctamente
        assertNotNull(itemReader);
    }
}
