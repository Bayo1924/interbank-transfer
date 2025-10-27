package com.reto.interbank.transfer.transaction.controller;

import com.reto.interbank.transfer.transaction.dto.request.TransactionBatchRequest;
import com.reto.interbank.transfer.transaction.dto.request.TransferInterbankRequest;
import com.reto.interbank.transfer.transaction.dto.response.MovementResponse;
import com.reto.interbank.transfer.transaction.dto.response.TransferDetailResponse;
import com.reto.interbank.transfer.transaction.dto.response.TransferResponse;
import com.reto.interbank.transfer.transaction.service.IMovementService;
import com.reto.interbank.transfer.transaction.service.ITransactionService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.net.URI;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/transaction")
@CrossOrigin(origins = "*")
public class TransactionController {

    private final ITransactionService transactionService;
    private final IMovementService movementService;

    @GetMapping
    public ResponseEntity<List<TransferResponse>> getAll(){
        return ResponseEntity.ok(transactionService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransferDetailResponse> getById(@PathVariable String id){
        return ResponseEntity.ok(transactionService.getTransfer(id));
    }

    @GetMapping("/movement/{accountNumber}")
    public ResponseEntity<List<MovementResponse>> getByAccountNumber(@PathVariable String accountNumber){
        return ResponseEntity.ok(movementService.getMovementsByAccountNumber(accountNumber));
    }


    @PostMapping
    public ResponseEntity<TransferDetailResponse> generateTransfer(@RequestBody TransferInterbankRequest transferRequest,
                                                                   final HttpServletRequest req) {
        TransferDetailResponse transferResponse = transactionService.createTransaction(transferRequest);
        URI location = URI.create(req.getRequestURL().toString().concat("/").concat(transferResponse.getTransferId()));
        return ResponseEntity.created(location).body(transferResponse);
    }

    @PostMapping("/batch")
    public ResponseEntity<TransferDetailResponse> generateTransferBatch(@RequestBody TransactionBatchRequest transactionBatchRequest,
                                                                        final HttpServletRequest req) {
        TransferDetailResponse transferResponse = transactionService.createTransactionFromBatch(transactionBatchRequest);
        URI location = URI.create(req.getRequestURL().toString().concat("/").concat(transferResponse.getTransferId()));
        return ResponseEntity.created(location).body(transferResponse);
    }

}
