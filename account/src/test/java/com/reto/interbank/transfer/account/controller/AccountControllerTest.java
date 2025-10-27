package com.reto.interbank.transfer.account.controller;

import com.reto.interbank.transfer.account.dto.request.AccountRequest;
import com.reto.interbank.transfer.account.dto.response.AccountResponse;
import com.reto.interbank.transfer.account.model.CurrencyType;
import com.reto.interbank.transfer.account.service.IAccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountControllerTest {

    @Mock
    private IAccountService accountService;

    @Mock
    private HttpServletRequest httpServletRequest;

    @InjectMocks
    private AccountController accountController;

    private AccountRequest accountRequest;
    private AccountResponse accountResponse;

    @BeforeEach
    void setUp() {
        accountRequest = new AccountRequest();
        accountRequest.setName("John Doe");
        accountRequest.setBalance(new BigDecimal("1000.00"));
        accountRequest.setCurrencyType(CurrencyType.USD);

        accountResponse = AccountResponse.builder()
                .id("123e4567-e89b-12d3-a456-426614174000")
                .name("John Doe")
                .balance(new BigDecimal("1000.00"))
                .number("12345678901234")
                .externalNumber("00112345678901234001")
                .currency(CurrencyType.USD)
                .build();
    }

    @Test
    @DisplayName("Get all accounts should return list of accounts")
    void getAllAccountsShouldReturnListOfAccounts() {
        List<AccountResponse> expectedAccounts = Arrays.asList(accountResponse);
        when(accountService.getAccounts()).thenReturn(expectedAccounts);

        ResponseEntity<List<AccountResponse>> response = accountController.getAllAccounts();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).hasSize(1);
        assertThat(response.getBody().get(0).getName()).isEqualTo("John Doe");
    }

    @Test
    @DisplayName("Get account by number should return account")
    void getAccountShouldReturnAccount() {
        String accountNumber = "12345678901234";
        when(accountService.getAccount(accountNumber)).thenReturn(accountResponse);

        ResponseEntity<AccountResponse> response = accountController.getAccount(accountNumber);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().getName()).isEqualTo("John Doe");
        assertThat(response.getBody().getNumber()).isEqualTo(accountNumber);
    }

    @Test
    @DisplayName("Create account should return created account")
    void createShouldReturnCreatedAccount() {
        when(accountService.createAccount( any(AccountRequest.class) )).thenReturn(accountResponse);
        when(httpServletRequest.getRequestURL()).thenReturn(new StringBuffer("http://localhost:8080/api/v1/account"));

        ResponseEntity<AccountResponse> response = accountController.create(accountRequest, httpServletRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody().getName()).isEqualTo("John Doe");
        assertThat(response.getHeaders().getLocation().toString()).isEqualTo("http://localhost:8080/api/v1/account/12345678901234");
    }
}
