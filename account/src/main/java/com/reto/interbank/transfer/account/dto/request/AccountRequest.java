package com.reto.interbank.transfer.account.dto.request;

import com.reto.interbank.transfer.account.model.CurrencyType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

/*to JSON example:
{
    "name": "John Doe",
    "balance": 1000,
    "currencyType": "USD"
}
*/
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class AccountRequest {

    @NotNull(message = "Name is required")
    private String name;

    @NotNull(message = "Balance is required")
    @PositiveOrZero(message = "Balance must be zero or positive")
    private BigDecimal balance;

    @NotNull(message = "Currency type is required")
    private CurrencyType currencyType;
}
