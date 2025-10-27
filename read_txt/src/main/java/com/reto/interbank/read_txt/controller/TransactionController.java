package com.reto.interbank.read_txt.controller;

import com.reto.interbank.read_txt.job.model.TransactionResult;
import com.reto.interbank.read_txt.service.ITransactionBatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transaction")
public class TransactionController {

  @Autowired
  private ITransactionBatchService batchService;

  @PostMapping("/process")
  public ResponseEntity<List<TransactionResult>> processTransactions() {
    try {
      List<TransactionResult> results = batchService.processTransactions();
      return ResponseEntity.ok(results);
    } catch (Exception e) {
      return ResponseEntity.internalServerError().build();
    }
  }

  @PostMapping("/retry-failed")
  public ResponseEntity<List<TransactionResult>> retryFailed() {
    try {
      List<TransactionResult> results = batchService.retryFailedTransactions();
      return ResponseEntity.ok(results);
    } catch (Exception e) {
      return ResponseEntity.internalServerError().build();
    }
  }
}
