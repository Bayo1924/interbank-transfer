package com.reto.interbank.transfer.transaction.dto.response;

import com.reto.interbank.transfer.transaction.model.CurrencyType;
import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@Setter
public class TransferResponse {
    private String transferId;
    private String accountFrom;
    private String accountTo;
    private BigDecimal amount;
    private CurrencyType currency;
    private String operationDate;
    private String status;
}
