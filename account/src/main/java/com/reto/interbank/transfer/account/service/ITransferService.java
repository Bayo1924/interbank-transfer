package com.reto.interbank.transfer.account.service;

import com.reto.interbank.transfer.account.dto.request.transaction.TransferInterbankRequest;
import com.reto.interbank.transfer.account.dto.response.transfer.TransferResponse;

public interface ITransferService {
    TransferResponse transfer(TransferInterbankRequest request);
}
