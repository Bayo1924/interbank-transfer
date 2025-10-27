package com.reto.interbank.transfer.account.model;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class AccountNumberHelper {

    private static final Random RANDOM = new Random();

    public String generateAccountNumber() {
        StringBuilder accountNumber = new StringBuilder();
        accountNumber.append(RANDOM.nextInt(3) + 1);
        for (int i = 1; i < 14; i++) {
            accountNumber.append(RANDOM.nextInt(10));
        }
        return accountNumber.toString();
    }

    public String generateExternalAccountNumber(String accountNumber, Long bankId, String currency) {
        String bankCode = String.format("%03d", bankId);

        String currencyCode = currency.equals("USD") ? "001" : "002";

        return bankCode + accountNumber + currencyCode;
    }

}
