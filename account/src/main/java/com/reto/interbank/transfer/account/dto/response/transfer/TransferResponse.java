package com.reto.interbank.transfer.account.dto.response.transfer;

import com.reto.interbank.transfer.account.model.CurrencyType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class TransferResponse {
    private final String transferId;
    private final TransferAccountResponse accountFrom;
    private final TransferAccountResponse accountTo;
    private final BigDecimal amount;
    private final CurrencyType currencyType;
    private final BigDecimal rate;
    private final String status;
    private final String operationDate;
}
