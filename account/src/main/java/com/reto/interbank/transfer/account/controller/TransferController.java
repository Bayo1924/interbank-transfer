package com.reto.interbank.transfer.account.controller;

import com.reto.interbank.transfer.account.dto.request.transaction.TransferInterbankRequest;
import com.reto.interbank.transfer.account.service.ITransferService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

//http://localhost:8080/api/v1/account/transfer
@RestController
@AllArgsConstructor
@RequestMapping("api/v1/account/transfer")
@CrossOrigin(origins = "*")
public class TransferController {

    private final ITransferService transferService;

    @PostMapping
    public ResponseEntity<?> createTransfer(@Valid @RequestBody TransferInterbankRequest request) {
        return ResponseEntity.ok(
                transferService.transfer(request)
        );
    }

}
