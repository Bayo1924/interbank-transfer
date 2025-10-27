package com.reto.interbank.transfer.transaction.service.impl;

import com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest;
import com.reto.interbank.transfer.transaction.dto.request.TransactionBatchRequest;
import com.reto.interbank.transfer.transaction.dto.request.TransferInterbankRequest;
import com.reto.interbank.transfer.transaction.dto.response.AccountResponse;
import com.reto.interbank.transfer.transaction.dto.response.TransferAccountResponse;
import com.reto.interbank.transfer.transaction.dto.response.TransferDetailResponse;
import com.reto.interbank.transfer.transaction.dto.response.TransferResponse;
import com.reto.interbank.transfer.transaction.exception.FailedTransferException;
import com.reto.interbank.transfer.transaction.model.CurrencyType;
import com.reto.interbank.transfer.transaction.model.Movement;
import com.reto.interbank.transfer.transaction.model.MovementType;
import com.reto.interbank.transfer.transaction.model.Transaction;
import com.reto.interbank.transfer.transaction.repository.IMovementRepository;
import com.reto.interbank.transfer.transaction.repository.ITransactionRepository;
import com.reto.interbank.transfer.transaction.service.IAccountClient;
import com.reto.interbank.transfer.transaction.service.ITransactionService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class TransactionServiceImpl implements ITransactionService {

    private final IAccountClient accountClient;
    private final ITransactionRepository transactionRepository;
    private final IMovementRepository movementRepository;
    private final AmountConverterHelper amountConverterHelper;

    @Override
    @Transactional(readOnly = true)
    public List<TransferResponse> findAll() {
        return  transactionRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private TransferResponse toResponse(Transaction transaction) {
        return TransferResponse.builder()
                .accountTo(transaction.getAccountTo())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .accountFrom(transaction.getAccountFrom())
                .status(transaction.getStatus())
                .transferId(transaction.getTransferId())
                .operationDate(transaction.getOperationDate())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public TransferDetailResponse getTransfer(String transferId) {
        Transaction transaction = transactionRepository.findByTransferId(transferId)
                .orElseThrow(() -> new FailedTransferException("Transfer not found"));

        AccountResponse fromAccount = accountClient.getAccount(transaction.getAccountFrom()).getBody();
        AccountResponse toAccount = accountClient.getAccount(transaction.getAccountTo()).getBody();

        TransferAccountResponse fromTransfer = TransferAccountResponse.builder()
                .name(fromAccount.getName())
                .number(fromAccount.getNumber())
                .externalNumber(fromAccount.getExternalNumber())
                .currency(fromAccount.getCurrency())
                .build();

        TransferAccountResponse toTransfer = TransferAccountResponse.builder()
                .name(toAccount.getName())
                .number(toAccount.getNumber())
                .externalNumber(toAccount.getExternalNumber())
                .currency(toAccount.getCurrency())
                .build();

        return TransferDetailResponse.builder()
                .accountFrom(fromTransfer)
                .accountTo(toTransfer)
                .amount(transaction.getAmount())
                .rate(transaction.getExchangeRate())
                .operationDate(transaction.getOperationDate())
                .currencyType(transaction.getCurrency())
                .transferId(transferId)
                .status(transaction.getStatus())
                .build();
    }

    @Override
    @Transactional
    public TransferDetailResponse createTransaction(TransferInterbankRequest transferRequest) {
      // Validar que el request no sea null
      if (transferRequest == null) {
          throw new FailedTransferException("Transfer request cannot be null");
      }

      ResponseEntity<TransferDetailResponse> response = accountClient.createTransfer(transferRequest);
      TransferDetailResponse transferDetailResponse = response.getBody();

      // Validar que la respuesta no sea null
      if (transferDetailResponse == null) {
          throw new FailedTransferException("Transfer response cannot be null");
      }

      if (response.getStatusCode().is2xxSuccessful()) {
          // Validar que los campos requeridos no sean null
          if (transferDetailResponse.getAccountFrom() == null || transferDetailResponse.getAccountTo() == null) {
              throw new FailedTransferException("Account information cannot be null");
          }

          Transaction transaction = fromResponse(transferDetailResponse);

          CurrencyType type = transferDetailResponse.getCurrencyType();
          CurrencyType fromCurrency = transferDetailResponse.getAccountFrom().getCurrency();
          CurrencyType toCurrency = transferDetailResponse.getAccountTo().getCurrency();

          Movement movementFrom = Movement.builder()
                  .number(transferDetailResponse.getAccountFrom().getNumber())
                  .type(MovementType.DEBIT)
                  .operationDate(transferDetailResponse.getOperationDate())
                  .amount(
                          fromCurrency.equals(type)
                          ? transferDetailResponse.getAmount()
                          : amountConverterHelper.convert(transferRequest.getAmount(), type.name(), fromCurrency.name())
                  )
                  .build();

          Movement movementTo = Movement.builder()
                  .type(MovementType.CREDIT)
                  .number(transferDetailResponse.getAccountTo().getNumber())
                  .operationDate(transferDetailResponse.getOperationDate())
                  .amount(
                          toCurrency.equals(type)
                                  ? transferDetailResponse.getAmount()
                                  : amountConverterHelper.convert(transferRequest.getAmount(), type.name(), toCurrency.name())
                  )
                  .build();

          movementRepository.saveAll(List.of(movementFrom, movementTo));
          transactionRepository.save(transaction);
          return transferDetailResponse;
      }

      throw new FailedTransferException("Transfer failed");
    }

    @Override
    public TransferDetailResponse createTransactionFromBatch(TransactionBatchRequest transactionBatchRequest) {

      TransferInterbankRequest transferInterbankRequest = TransferInterbankRequest.builder()
              .accountFrom(AccountInterbankTargetRequest.builder()
                  .number(transactionBatchRequest.getOriginAccount())
                  .build()
              )
              .accountTo(AccountInterbankTargetRequest.builder()
                  .number(transactionBatchRequest.getDestinationAccount())
                  .build()
              )
              .amount(transactionBatchRequest.getAmount())
              .currencyType(CurrencyType.valueOf(transactionBatchRequest.getCurrency()))
              .build();

      if (transferInterbankRequest == null) {
        throw new FailedTransferException("Transfer request cannot be null");
      }

      ResponseEntity<TransferDetailResponse> response = accountClient.createTransfer(transferInterbankRequest);
      TransferDetailResponse transferDetailResponse = response.getBody();

      if (transferDetailResponse == null) {
        throw new FailedTransferException("Transfer response cannot be null");
      }

      Transaction transaction = Transaction.builder()
              .transferId(transactionBatchRequest.getTransferId())
              .accountFrom(transactionBatchRequest.getOriginAccount())
              .accountTo(transactionBatchRequest.getDestinationAccount())
              .amount(transactionBatchRequest.getAmount())
              .currency(CurrencyType.valueOf(transactionBatchRequest.getCurrency()))
              .operationDate(transactionBatchRequest.getDate())
              .exchangeRate(transferDetailResponse.getRate())
              .transactionType("TRANSFER")
              .status("SUCCESSFUL")
              .build();

      CurrencyType type = transferDetailResponse.getCurrencyType();
      CurrencyType fromCurrency = transferDetailResponse.getAccountFrom().getCurrency();
      CurrencyType toCurrency = transferDetailResponse.getAccountTo().getCurrency();

      Movement movementFrom = Movement.builder()
          .number(transferDetailResponse.getAccountFrom().getNumber())
          .type(MovementType.DEBIT)
          .operationDate(transactionBatchRequest.getDate())
          .amount(
              fromCurrency.equals(type)
                  ? transferDetailResponse.getAmount()
                  : amountConverterHelper.convert(transferInterbankRequest.getAmount(), type.name(), fromCurrency.name())
          )
          .build();

      Movement movementTo = Movement.builder()
          .type(MovementType.CREDIT)
          .number(transferDetailResponse.getAccountTo().getNumber())
          .operationDate(transactionBatchRequest.getDate())
          .amount(
              toCurrency.equals(type)
                  ? transferDetailResponse.getAmount()
                  : amountConverterHelper.convert(transferInterbankRequest.getAmount(), type.name(), toCurrency.name())
          )
          .build();

      movementRepository.saveAll(List.of(movementFrom, movementTo));
      transactionRepository.save(transaction);

      return TransferDetailResponse.builder()
          .accountFrom(transferDetailResponse.getAccountFrom())
          .accountTo(transferDetailResponse.getAccountTo())
          .amount(transferDetailResponse.getAmount())
          .currencyType(transferDetailResponse.getCurrencyType())
          .operationDate(transactionBatchRequest.getDate())
          .rate(transferDetailResponse.getRate())
          .transferId(transactionBatchRequest.getTransferId())
          .status(transferDetailResponse.getStatus())
          .build();
    }

    private Transaction fromResponse(TransferDetailResponse transferDetailResponse) {
          return Transaction.builder()
                  .transferId(transferDetailResponse.getTransferId())
                  .accountFrom(transferDetailResponse.getAccountFrom().getNumber())
                  .accountTo(transferDetailResponse.getAccountTo().getExternalNumber())
                  .amount(transferDetailResponse.getAmount())
                  .currency(transferDetailResponse.getCurrencyType())
                  .operationDate(transferDetailResponse.getOperationDate())
                  .exchangeRate(transferDetailResponse.getRate())
                  .transactionType("TRANSFER")
                  .status(transferDetailResponse.getStatus())
                  .build();
    }
}
