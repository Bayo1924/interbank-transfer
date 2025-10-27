package com.reto.interbank.transfer.account.service;

import com.reto.interbank.transfer.account.dto.request.AccountRequest;
import com.reto.interbank.transfer.account.dto.response.AccountResponse;

import java.util.List;
import java.util.Optional;

public interface IAccountService {
    AccountResponse createAccount(AccountRequest accountRequest);
    List<AccountResponse> getAccounts();
    AccountResponse getAccount(String accountNumber);
}
