package com.reto.interbank.transfer.account.dto.response.transfer;

import com.reto.interbank.transfer.account.model.CurrencyType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@AllArgsConstructor
@Getter
@Builder
public class TransferAccountResponse {
  private final String name;
  private final String number;
  private final String externalNumber;
  private final CurrencyType currency;
}
