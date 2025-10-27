package com.reto.interbank.read_txt.service.feign;

import com.reto.interbank.read_txt.job.model.TransactionBatchRequest;
import com.reto.interbank.read_txt.job.model.TransferDetailResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "transaction", url = "${transaction.service.url}")
public interface TransactionClient {
    
    @PostMapping("/api/v1/transaction/batch")
    ResponseEntity<TransferDetailResponse> generateTransferBatch(@RequestBody TransactionBatchRequest transactionBatchRequest);
}
