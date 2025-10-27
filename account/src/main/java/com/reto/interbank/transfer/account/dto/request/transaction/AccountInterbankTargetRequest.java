package com.reto.interbank.transfer.account.dto.request.transaction;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@AllArgsConstructor
@Getter
@NoArgsConstructor
@Setter
public class AccountInterbankTargetRequest {

  @NotBlank(message = "From account number is required")
  @Pattern(regexp = "^(?:.{14}|.{20})$", message = "The account number must have 14 or 20 digits")
  private String number;
}
