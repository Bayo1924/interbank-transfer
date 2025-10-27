package com.reto.interbank.transfer.transaction.dto.request;

import lombok.*;

import java.math.BigDecimal;


/*to json example :
{
    "transferId": "123456789",
    "date": "2022-01-01",
    "originAccount": "123456789",
    "destinationAccount": "987654321",
    "amount": 100,
    "currency": "USD",
    "exchangeRate": 1.2
}
*/

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionBatchRequest {
  private String transferId;
  private String date;
  private String originAccount;
  private String destinationAccount;
  private BigDecimal amount;
  private String currency;
}
