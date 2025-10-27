package com.reto.interbank.transfer.account.service.impl;

import com.reto.interbank.transfer.account.dto.request.transaction.AccountInterbankTargetRequest;
import com.reto.interbank.transfer.account.dto.request.transaction.TransferInterbankRequest;
import com.reto.interbank.transfer.account.dto.response.transfer.TransferResponse;
import com.reto.interbank.transfer.account.exception.AccountNotFoundException;
import com.reto.interbank.transfer.account.exception.InvalidAmountException;
import com.reto.interbank.transfer.account.model.Account;
import com.reto.interbank.transfer.account.model.CurrencyType;
import com.reto.interbank.transfer.account.repository.IAccountRepository;
import com.reto.interbank.transfer.account.service.IAccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransferServiceImplEdgeCasesTest {

    @Mock
    private IAccountService accountService;

    @Mock
    private IAccountRepository repository;

    @Mock
    private AmountConverterHelper amountConverterHelper;

    @InjectMocks
    private TransferServiceImpl transferService;

    private TransferInterbankRequest transferRequest;
    private Account fromAccount;
    private Account toAccount;

    @BeforeEach
    void setUp() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest();
        accountFrom.setNumber("12345678901234");

        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest();
        accountTo.setNumber("0019876543210987001");

        transferRequest = new TransferInterbankRequest();
        transferRequest.setAccountFrom(accountFrom);
        transferRequest.setAccountTo(accountTo);
        transferRequest.setAmount(new BigDecimal("100.00"));
        transferRequest.setCurrencyType(CurrencyType.USD);

        fromAccount = Account.builder()
                .id("from-account-id")
                .name("John Doe")
                .balance(new BigDecimal("1000.00"))
                .currency(CurrencyType.USD)
                .number("12345678901234")
                .externalNumber("00112345678901234001")
                .build();

        toAccount = Account.builder()
                .id("to-account-id")
                .name("Jane Doe")
                .balance(new BigDecimal("500.00"))
                .currency(CurrencyType.USD)
                .number("98765432109876")
                .externalNumber("0019876543210987001")
                .build();
    }

    @Test
    @DisplayName("Transfer with zero amount should be rejected")
    void transferWithZeroAmountShouldBeRejected() {
        transferRequest.setAmount(BigDecimal.ZERO);

        assertThatThrownBy(() -> transferService.transfer(transferRequest))
                .isInstanceOf(InvalidAmountException.class)
                .hasMessage("Transfer amount must be greater than zero");
    }

    @Test
    @DisplayName("Transfer with very large amount should work correctly")
    void transferWithVeryLargeAmountShouldWorkCorrectly() {
        fromAccount.setBalance(new BigDecimal("2000000.00")); // Sufficient balance
        transferRequest.setAmount(new BigDecimal("999999.99"));
        when(repository.findByNumber("12345678901234")).thenReturn(Optional.of(fromAccount));
        when(repository.findByExternalNumber("0019876543210987001")).thenReturn(Optional.of(toAccount));
        when(amountConverterHelper.getRate("USD", "USD")).thenReturn(BigDecimal.ONE);
        when(repository.saveAll(any())).thenReturn(Arrays.asList(fromAccount, toAccount));

        TransferResponse response = transferService.transfer(transferRequest);

        assertThat(response.getStatus()).isEqualTo("SUCCESSFUL");
        assertThat(response.getAmount()).isEqualByComparingTo("999999.99");
        assertThat(response.getCurrencyType()).isEqualTo(CurrencyType.USD);
    }

    @Test
    @DisplayName("Transfer with very small amount should work correctly")
    void transferWithVerySmallAmountShouldWorkCorrectly() {
        transferRequest.setAmount(new BigDecimal("0.01"));
        when(repository.findByNumber("12345678901234")).thenReturn(Optional.of(fromAccount));
        when(repository.findByExternalNumber("0019876543210987001")).thenReturn(Optional.of(toAccount));
        when(amountConverterHelper.getRate("USD", "USD")).thenReturn(BigDecimal.ONE);
        when(repository.saveAll(any())).thenReturn(Arrays.asList(fromAccount, toAccount));

        TransferResponse response = transferService.transfer(transferRequest);

        assertThat(response.getStatus()).isEqualTo("SUCCESSFUL");
        assertThat(response.getAmount()).isEqualByComparingTo("0.01");
        assertThat(response.getCurrencyType()).isEqualTo(CurrencyType.USD);
    }

    @Test
    @DisplayName("Transfer with PEN currency should work correctly")
    void transferWithPENCurrencyShouldWorkCorrectly() {
        transferRequest.setCurrencyType(CurrencyType.PEN);
        fromAccount.setCurrency(CurrencyType.PEN);
        toAccount.setCurrency(CurrencyType.PEN);
        
        when(repository.findByNumber("12345678901234")).thenReturn(Optional.of(fromAccount));
        when(repository.findByExternalNumber("0019876543210987001")).thenReturn(Optional.of(toAccount));
        when(amountConverterHelper.getRate("PEN", "PEN")).thenReturn(BigDecimal.ONE);
        when(repository.saveAll(any())).thenReturn(Arrays.asList(fromAccount, toAccount));

        TransferResponse response = transferService.transfer(transferRequest);

        assertThat(response.getStatus()).isEqualTo("SUCCESSFUL");
        assertThat(response.getAmount()).isEqualByComparingTo("100.00");
        assertThat(response.getCurrencyType()).isEqualTo(CurrencyType.PEN);
    }
}
