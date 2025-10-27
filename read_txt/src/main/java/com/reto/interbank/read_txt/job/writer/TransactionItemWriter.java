package com.reto.interbank.read_txt.job.writer;

import com.reto.interbank.read_txt.job.model.TransactionResult;
import lombok.Getter;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.item.file.transform.DelimitedLineAggregator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.io.FileSystemResource;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/*¿Qué hace?
- Es el componente que solo se encarga de escribir resultados
- Recibe un lote de TransactionResult ya procesados
- Los guarda en una lista para después escribirlos al archivo
- Es como un empleado que solo archiva documentos ya procesados*/
@Component
public class TransactionItemWriter implements ItemWriter<TransactionResult> {
    
    @Getter
    private final List<TransactionResult> results = new ArrayList<>();
    
    @Autowired
    private JobLauncher jobLauncher;
    
    @Autowired
    @Lazy
    private Job processRetryJob;

    /*¿Qué hace?
    Recibe una lista de TransactionResult ya procesados(POR EL TransactionItemProcessor) y:
    1. Los guarda en la lista de resultados
    2. No hace llamadas al microservicio (eso lo hace el Processor)
    3. Solo se encarga de almacenar los resultados

    ¿Por qué se le pasa una lista?
    Porque Spring Batch procesa en lotes (chunks):
    - Si tienes 25 transacciones y chunk=10
    - El writer se ejecuta 3 veces:
      -- 1ra vez: recibe 10 TransactionResult
      -- 2da vez: recibe 10 TransactionResult
      -- 3ra vez: recibe 5 TransactionResult
    ¿Dónde se usa?
    Se usa automáticamente por Spring Batch cuando ejecuta el Step.*/
    @Override
    public void write(@NonNull List<? extends TransactionResult> items) {
        // Solo guarda los resultados que ya vienen procesados
      results.addAll(items);
    }

    public void clearResults() {
        results.clear();
    }
    
    /**
     * Escribe los resultados de las transacciones a un archivo
     * @param results Lista de resultados de transacciones
     */
    public void writeResultsToFile(List<TransactionResult> results) {
        try {
            // Si results es null, usar lista vacía
            if (results == null) {
                results = new ArrayList<>();
            }
            
            // Usar carpeta temporal con nombre único para evitar conflictos
            String timestamp = String.valueOf(System.currentTimeMillis());
            String outputPath = System.getProperty("java.io.tmpdir") + "/transactions_result_" + timestamp + ".txt";
            
            FlatFileItemWriter<TransactionResult> writer = new FlatFileItemWriterBuilder<TransactionResult>()
                .name("transactionResultWriter")
                .resource(new FileSystemResource(outputPath))
                .lineAggregator(new DelimitedLineAggregator<>() {{
                    setDelimiter(";");
                    setFieldExtractor(item -> new String[]{
                        item.getTransferId(),
                        item.getCode(),
                        item.getMessage()
                    });
                }})
                .headerCallback(fileWriter -> fileWriter.write("transferId;code;message"))
                .build();

            writer.open(new ExecutionContext());
            writer.write(results);
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Reintenta las transacciones que fallaron
     * @return Lista de resultados de las transacciones reintentadas
     * @throws JobInstanceAlreadyCompleteException
     * @throws JobExecutionAlreadyRunningException
     * @throws JobParametersInvalidException
     * @throws JobRestartException
     */
    public List<TransactionResult> retryFailedTransactions() throws JobInstanceAlreadyCompleteException,
        JobExecutionAlreadyRunningException, JobParametersInvalidException, JobRestartException {
        
        try {
            // Usar rutas temporales con nombres únicos para evitar conflictos
            String tempDir = System.getProperty("java.io.tmpdir");
            String timestamp = String.valueOf(System.currentTimeMillis());
            String failedIdsPath = tempDir + "/failed_transferIds_" + timestamp + ".txt";
            String retryPath = tempDir + "/retry_transactions_" + timestamp + ".txt";
            
            // 1. Lee los transferIds que fallaron
            List<String> failedTransferIds = Files.readAllLines(Paths.get(failedIdsPath));
            
            // 2. Lee el archivo original completo
            List<String> originalLines = Files.readAllLines(Paths.get("src/main/resources/input/transactions.txt"));
            
            // 3. Filtra solo las líneas que fallaron
            List<String> retryLines = new ArrayList<>();
            retryLines.add(originalLines.get(0)); // Header
            
            for (String line : originalLines) {
                if (line.contains(";")) {
                    String transferId = line.split(";")[0];
                    if (failedTransferIds.contains(transferId)) {
                        retryLines.add(line);
                    }
                }
            }
            
            // 4. Crea archivo temporal con solo los que fallaron
            Files.write(Paths.get(retryPath), retryLines);
            
            // 5. Procesa el archivo de reintentos
            clearResults();
            JobParameters jobParameters = new JobParametersBuilder()
                .addLong("time", System.currentTimeMillis())
                .toJobParameters();
            jobLauncher.run(processRetryJob, jobParameters);
            
            List<TransactionResult> results = getResults();
            writeResultsToFile(results);
            
            // 6. Limpia el archivo de fallidos
            Files.write(Paths.get(failedIdsPath), "".getBytes());
            
            return results;
        } catch (IOException e) {
            throw new RuntimeException("Error processing failed transactions", e);
        }
    }
}
