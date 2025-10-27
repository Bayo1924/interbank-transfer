package com.reto.interbank.read_txt.job.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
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
