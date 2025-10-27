package com.reto.interbank.transfer.account.dto.request.transaction;

import com.reto.interbank.transfer.account.model.CurrencyType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.*;
import java.math.BigDecimal;

/*to JSON example:
{
    "accountFrom": {
        "number": "123456789"
    },
    "accountTo": {
        "number": "987654321"
    },
    "amount": 100,
    "currencyType": "USD"
}
*/
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class TransferInterbankRequest {
  @NotNull(message = "Name is required")
  private AccountInterbankTargetRequest accountFrom;

  @NotNull(message = "Name is required")
  private AccountInterbankTargetRequest accountTo;

  @NotNull(message = "Amount is required")
  @DecimalMin(value = "0.01", message = "Transfer amount must be at least $0.01")
  private BigDecimal amount;

  @NotNull(message = "CurrencyType is required")
  private CurrencyType currencyType;
}
