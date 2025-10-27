package com.reto.interbank.read_txt.job.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/*
- Modelo para leer los datos del archivo TXT de entrada
- Tiene los mismos campos que TransactionBatchRequest pero se usa para el mapeo desde el archivo
*/
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Transaction {
    private String transferId;
    private String date;
    private String originAccount;
    private String destinationAccount;
    private BigDecimal amount;
    private String currency;
}
