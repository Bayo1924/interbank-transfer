package com.reto.interbank.read_txt.job.reader;

import com.reto.interbank.read_txt.job.model.Transaction;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Component;

@Component
public class TransactionItemReader {

    /*¿Qué hace?
    - Es como un empleado que lee el archivo TXT línea por línea
    - Salta la primera línea (encabezado)
    - Divide cada línea por punto y coma (;)
    - Convierte cada línea en un objeto Transaction
    - Ejemplo: "uuid1;2025-10-21;00123456789012345678;12345678912345;100.00;PEN" → Objeto Transaction*/
    public FlatFileItemReader<Transaction> reader(String inputFile) {
        return new FlatFileItemReaderBuilder<Transaction>()
              /*- Es un identificador único para este reader
                - Puede ser cualquier string que quieras
                - Se usa para logging y monitoreo
                - Si tienes múltiples readers, cada uno debe tener un nombre diferente*/
                .name("transactionItemReader")
                .resource(new FileSystemResource(inputFile))
                .linesToSkip(1)
                .lineTokenizer(new DelimitedLineTokenizer() {{
                  //En este caso el delimitador es punto y coma
                    setDelimiter(";");
                    /*¿Los campos deben coincidir?
                    SÍ Deben coincidir exactamente
                    El orden importa y los nombres deben ser idénticos.*/
                    setNames("transferId", "date", "originAccount", "destinationAccount", "amount", "currency");
                }})
                .fieldSetMapper(new BeanWrapperFieldSetMapper<>() {{
                  setTargetType(Transaction.class);
                }})
                .build();
    }

}
