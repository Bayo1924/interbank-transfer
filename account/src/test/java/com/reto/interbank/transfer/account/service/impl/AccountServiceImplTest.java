package com.reto.interbank.transfer.account.service.impl;

import com.reto.interbank.transfer.account.dto.request.AccountRequest;
import com.reto.interbank.transfer.account.dto.response.AccountResponse;
import com.reto.interbank.transfer.account.exception.AccountNotFoundException;
import com.reto.interbank.transfer.account.model.Account;
import com.reto.interbank.transfer.account.model.AccountNumberHelper;
import com.reto.interbank.transfer.account.model.CurrencyType;
import com.reto.interbank.transfer.account.repository.IAccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountServiceImplTest {

    @Mock
    private IAccountRepository accountRepository;

    @Mock
    private AccountNumberHelper accountNumberHelper;

    @InjectMocks
    private AccountServiceImpl accountService;

    private AccountRequest accountRequest;
    private Account savedAccount;

    @BeforeEach
    void setUp() {
        accountRequest = new AccountRequest();
        accountRequest.setName("John Doe");
        accountRequest.setBalance(new BigDecimal("1000.00"));
        accountRequest.setCurrencyType(CurrencyType.USD);

        savedAccount = Account.builder()
                .id("123e4567-e89b-12d3-a456-426614174000")
                .name("John Doe")
                .balance(new BigDecimal("1000.00"))
                .currency(CurrencyType.USD)
                .number("12345678901234")
                .externalNumber("00112345678901234001")
                .build();
    }

    @Test
    @DisplayName("Create account should return account response")
    void createAccountShouldReturnAccountResponse() {
        when(accountNumberHelper.generateAccountNumber()).thenReturn("12345678901234");
        when(accountNumberHelper.generateExternalAccountNumber(anyString(), any(), anyString()))
                .thenReturn("00112345678901234001");
        when(accountRepository.save(any(Account.class))).thenReturn(savedAccount);

        AccountResponse response = accountService.createAccount(accountRequest);

        assertThat(response.getName()).isEqualTo("John Doe");
        assertThat(response.getBalance()).isEqualByComparingTo("1000.00");
        assertThat(response.getNumber()).isEqualTo("12345678901234");
        assertThat(response.getExternalNumber()).isEqualTo("00112345678901234001");
        assertThat(response.getCurrency()).isEqualTo(CurrencyType.USD);
    }

    @Test
    @DisplayName("Get accounts should return list of accounts")
    void getAccountsShouldReturnListOfAccounts() {
        List<Account> accounts = Arrays.asList(savedAccount);
        when(accountRepository.findAll()).thenReturn(accounts);

        List<AccountResponse> response = accountService.getAccounts();

        assertThat(response).hasSize(1);
        assertThat(response.get(0).getName()).isEqualTo("John Doe");
    }

    @Test
    @DisplayName("Get account by number should return account")
    void getAccountByNumberShouldReturnAccount() {
        String accountNumber = "12345678901234";
        when(accountRepository.findByNumber(accountNumber)).thenReturn(Optional.of(savedAccount));

        AccountResponse response = accountService.getAccount(accountNumber);

        assertThat(response.getName()).isEqualTo("John Doe");
        assertThat(response.getNumber()).isEqualTo(accountNumber);
    }

    @Test
    @DisplayName("Get account by external number should return account")
    void getAccountByExternalNumberShouldReturnAccount() {
        String externalNumber = "00112345678901234001";
        when(accountRepository.findByExternalNumber(externalNumber)).thenReturn(Optional.of(savedAccount));

        AccountResponse response = accountService.getAccount(externalNumber);

        assertThat(response.getName()).isEqualTo("John Doe");
        assertThat(response.getExternalNumber()).isEqualTo(externalNumber);
    }

    @Test
    @DisplayName("Get account by number should throw exception when not found")
    void getAccountByNumberShouldThrowExceptionWhenNotFound() {
        String accountNumber = "12345678901234";
        when(accountRepository.findByNumber(accountNumber)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> accountService.getAccount(accountNumber))
                .isInstanceOf(AccountNotFoundException.class)
                .hasMessage("Account not found");
    }

    @Test
    @DisplayName("Get account by external number should throw exception when not found")
    void getAccountByExternalNumberShouldThrowExceptionWhenNotFound() {
        String externalNumber = "00112345678901234001";
        when(accountRepository.findByExternalNumber(externalNumber)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> accountService.getAccount(externalNumber))
                .isInstanceOf(AccountNotFoundException.class)
                .hasMessage("Account not found");
    }
}
