package com.reto.interbank.transfer.transaction.dto.response;

import com.reto.interbank.transfer.transaction.model.CurrencyType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Getter
@NoArgsConstructor
@Builder
public class TransferAccountResponse {
  private String name;
  private String number;
  private String externalNumber;
  private CurrencyType currency;
}
