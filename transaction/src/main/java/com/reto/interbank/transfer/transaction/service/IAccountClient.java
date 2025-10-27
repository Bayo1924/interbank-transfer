package com.reto.interbank.transfer.transaction.service;

import com.reto.interbank.transfer.transaction.dto.request.TransferInterbankRequest;
import com.reto.interbank.transfer.transaction.dto.response.AccountResponse;
import com.reto.interbank.transfer.transaction.dto.response.TransferDetailResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "account", url = "http://localhost:8080")
public interface IAccountClient {

    @GetMapping("/api/v1/account/{accountNumber}")
    ResponseEntity<AccountResponse> getAccount(@PathVariable String accountNumber);

    @PostMapping("api/v1/account/transfer")
    ResponseEntity<TransferDetailResponse> createTransfer(@RequestBody TransferInterbankRequest transferRequest);
}
