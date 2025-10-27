package com.reto.interbank.transfer.account.service.impl;

import com.reto.interbank.transfer.account.dto.request.AccountRequest;
import com.reto.interbank.transfer.account.dto.response.AccountResponse;
import com.reto.interbank.transfer.account.exception.AccountNotFoundException;
import com.reto.interbank.transfer.account.model.Account;
import com.reto.interbank.transfer.account.model.AccountNumberHelper;
import com.reto.interbank.transfer.account.repository.IAccountRepository;
import com.reto.interbank.transfer.account.service.IAccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements IAccountService {

    private final IAccountRepository  accountRepository;
    private final AccountNumberHelper  accountNumberHelper;

    @Override
    @Transactional
    public AccountResponse createAccount(AccountRequest accountRequest) {
        String accountNumber = accountNumberHelper.generateAccountNumber();
        String externalAccountNumber = accountNumberHelper
            .generateExternalAccountNumber(accountNumber, 1l, accountRequest.getCurrencyType().name());

        Account account = Account.builder()
            .name(accountRequest.getName())
            .balance(accountRequest.getBalance())
            .currency(accountRequest.getCurrencyType())
            .number(accountNumber)
            .externalNumber(externalAccountNumber)
            .build();

        Account accountSaved = accountRepository.save(account);
        return toResponse(accountSaved);
    }

    @Override
    public List<AccountResponse> getAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AccountResponse getAccount(String accountNumber) {
        if(accountNumber.length() > 14) {
            Account account = accountRepository.findByExternalNumber(accountNumber)
                    .orElseThrow(() -> new AccountNotFoundException("Account not found"));
            return toResponse(account);
        } else {
            Account account = accountRepository.findByNumber(accountNumber)
                    .orElseThrow(() -> new AccountNotFoundException("Account not found"));
            return toResponse(account);
        }
    }

    private AccountResponse toResponse(Account account) {
        return AccountResponse.builder()
            .id(account.getId())
            .name(account.getName())
            .balance(account.getBalance())
            .number(account.getNumber())
            .externalNumber(account.getExternalNumber())
            .currency(account.getCurrency())
            .build();
    }
}
