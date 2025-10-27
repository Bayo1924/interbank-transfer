package com.reto.interbank.read_txt.job.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class TransferAccountResponse {
    private String accountNumber;
    private String accountType;
    private String bankCode;
    private String bankName;
}
