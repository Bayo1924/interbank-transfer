package com.reto.interbank.read_txt.config;

import com.reto.interbank.read_txt.job.model.Transaction;
import com.reto.interbank.read_txt.job.model.TransactionResult;
import com.reto.interbank.read_txt.job.processor.TransactionItemProcessor;
import com.reto.interbank.read_txt.job.reader.TransactionItemReader;
import com.reto.interbank.read_txt.job.writer.TransactionItemWriter;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BatchConfig {

    /*¿Qué es?
    - Es una fábrica que Spring Batch te proporciona automáticamente
    - Te permite crear Jobs de forma programática
    - Es como un "constructor de trabajos" que Spring Batch maneja
    - Lo usamos en el Bean processTransactionJob()*/
    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    /*¿Qué es?
    - Es una fábrica para crear Steps (pasos) del Job
    - Te permite configurar el flujo de procesamiento
    - Es como un "constructor de pasos" que Spring Batch maneja
    - Lo usamos en el Bean processTransactionStep()*/
    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    /*¿Qué es?
    - Es tu componente personalizado que lee el archivo TXT
    - Tiene el método reader() que configura el FlatFileItemReader
    - Es como un "empleado lector" que tú creaste*/
    @Autowired
    private TransactionItemReader transactionItemReader;

    /*¿Qué es?
    - Es tu componente personalizado que procesa cada transacción
    - Convierte Transaction → TransactionResult (llamando al microservicio)
    - Es como un "empleado procesador" que tú creaste*/
    @Autowired
    private TransactionItemProcessor transactionItemProcessor;

    /*¿Qué es?
    - Es tu componente personalizado que escribe los resultados
    - Almacena los TransactionResult en su lista interna
    - Es como un "empleado escritor" que tú creaste*/
    @Autowired
    private TransactionItemWriter transactionItemWriter;

    /*¿Qué hace?
    - Define el flujo de trabajo completo
    - .chunk(10) significa: "Procesa 10 transacciones a la vez"
    - Es como un plan de producción que dice:
    - Lee 10 transacciones
    - Procesa cada una
    - Escribe los resultados
    - Repite hasta terminar*/
    @Bean
    public Step processTransactionStep() {
        return stepBuilderFactory.get("processTransactionStep")
                .<Transaction, TransactionResult> chunk(10)
                .reader(transactionItemReader.reader("src/main/resources/input/transactions.txt"))
                .processor(transactionItemProcessor)
                .writer(transactionItemWriter)
                .build();
    }

    @Bean
    public Step processRetryStep() {
        return stepBuilderFactory.get("processRetryStep")
                .<Transaction, TransactionResult> chunk(10)
                .reader(transactionItemReader.reader("src/main/resources/input/retry_transactions.txt"))
                .processor(transactionItemProcessor)
                .writer(transactionItemWriter)
                .build();
    }

    /*¿Para qué está pensado?
    - Define el Job completo (no solo el Step)
    - RunIdIncrementer() permite ejecutar el mismo job múltiples veces
    - .flow(processTransactionStep()) le dice qué Step ejecutar
    - .end() marca el final del job
    Es como el "plan maestro" que coordina todo el proceso.*/
    @Bean
    public Job processTransactionJob() {
        return jobBuilderFactory.get("processTransactionJob")
                .incrementer(new RunIdIncrementer())
                .flow(processTransactionStep())
                .end()
                .build();
    }

    @Bean
    public Job processRetryJob() {
        return jobBuilderFactory.get("processRetryJob")
                .incrementer(new RunIdIncrementer())
                .flow(processRetryStep())
                .end()
                .build();
    }
}
