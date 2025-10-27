package com.reto.interbank.transfer.transaction.service;

import com.reto.interbank.transfer.transaction.dto.request.TransactionBatchRequest;
import com.reto.interbank.transfer.transaction.dto.request.TransferInterbankRequest;
import com.reto.interbank.transfer.transaction.dto.response.TransferDetailResponse;
import com.reto.interbank.transfer.transaction.dto.response.TransferResponse;

import java.util.List;

public interface ITransactionService {

    List<TransferResponse> findAll();
    TransferDetailResponse getTransfer(String transferId);
    TransferDetailResponse createTransaction(TransferInterbankRequest transferRequest);
    TransferDetailResponse createTransactionFromBatch(TransactionBatchRequest transactionBatchRequest);

}
