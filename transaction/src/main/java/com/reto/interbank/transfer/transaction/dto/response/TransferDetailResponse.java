package com.reto.interbank.transfer.transaction.dto.response;

import com.reto.interbank.transfer.transaction.model.CurrencyType;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransferDetailResponse {
    private String transferId;
    private TransferAccountResponse accountFrom;
    private TransferAccountResponse accountTo;
    private BigDecimal amount;
    private CurrencyType currencyType;
    private BigDecimal rate;
    private String status;
    private String operationDate;
}
