package com.reto.interbank.transfer.transaction.dto.response;

import com.reto.interbank.transfer.transaction.model.CurrencyType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class AccountResponse {
    private final String id;
    private final String name;
    private final BigDecimal balance;
    private final String number;
    private final String externalNumber;
    private final CurrencyType currency;
}
