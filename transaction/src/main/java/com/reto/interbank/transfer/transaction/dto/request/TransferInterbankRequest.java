package com.reto.interbank.transfer.transaction.dto.request;

import com.reto.interbank.transfer.transaction.model.CurrencyType;
import lombok.*;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/*to JSON example:
{
    "from": {
        "accountNumber": "123456789",
        "currencyType": "USD"
    },
    "to": {
        "accountNumber": "987654321",
        "currencyType": "USD"
    },
    "amount": 100,
    "currencyType": "USD"
}
*/
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Builder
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
