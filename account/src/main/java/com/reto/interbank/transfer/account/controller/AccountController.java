package com.reto.interbank.transfer.account.controller;

import com.reto.interbank.transfer.account.dto.request.AccountRequest;
import com.reto.interbank.transfer.account.dto.response.AccountResponse;
import com.reto.interbank.transfer.account.service.IAccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.net.URI;
import java.util.List;

//http://localhost:8080/api/v1/account
@RestController
@CrossOrigin(origins = "*")
@AllArgsConstructor
@RequestMapping("/api/v1/account")
public class AccountController {

    private final IAccountService accountService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<AccountResponse>> getAllAccounts() {
        return ResponseEntity.ok(accountService.getAccounts());
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE, value = "/{accountNumber}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable String accountNumber) {
        return ResponseEntity.ok(accountService.getAccount(accountNumber));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AccountResponse> create(@Valid @RequestBody AccountRequest accountRequest, final HttpServletRequest request) {
        AccountResponse response = accountService.createAccount(accountRequest);
        URI location = URI.create(request.getRequestURL().toString().concat("/").concat(response.getNumber()));
        return ResponseEntity.created(location).body(response);
    }

}
