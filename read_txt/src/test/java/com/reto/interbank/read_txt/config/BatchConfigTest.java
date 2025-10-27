package com.reto.interbank.read_txt.config;

import com.reto.interbank.read_txt.job.processor.TransactionItemProcessor;
import com.reto.interbank.read_txt.job.reader.TransactionItemReader;
import com.reto.interbank.read_txt.job.writer.TransactionItemWriter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.transaction.PlatformTransactionManager;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class BatchConfigTest {

    @Mock
    private JobRepository jobRepository;

    @Mock
    private PlatformTransactionManager transactionManager;

    @Mock
    private TransactionItemReader reader;

    @Mock
    private TransactionItemProcessor processor;

    @Mock
    private TransactionItemWriter writer;

    @Mock
    private JobLauncher jobLauncher;

    @InjectMocks
    private BatchConfig batchConfig;

    @Test
    void contextLoads() {
        assertNotNull(batchConfig);
    }

    @Test
    void batchConfig_ShouldBeInstantiable() {
        BatchConfig config = new BatchConfig();

        assertNotNull(config);
    }
}
