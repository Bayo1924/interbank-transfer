package com.reto.interbank.transfer.account.service.impl;

import com.reto.interbank.transfer.account.dto.request.transaction.TransferInterbankRequest;
import com.reto.interbank.transfer.account.dto.response.transfer.TransferAccountResponse;
import com.reto.interbank.transfer.account.dto.response.transfer.TransferResponse;
import com.reto.interbank.transfer.account.exception.AccountNotFoundException;
import com.reto.interbank.transfer.account.exception.InvalidAmountException;
import com.reto.interbank.transfer.account.model.Account;
import com.reto.interbank.transfer.account.repository.IAccountRepository;
import com.reto.interbank.transfer.account.service.IAccountService;
import com.reto.interbank.transfer.account.service.ITransferService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.UUID;

@Service
@AllArgsConstructor
public class TransferServiceImpl implements ITransferService {

    private final IAccountService accountService;
    private final IAccountRepository repository;
    private final AmountConverterHelper amountConverterHelper;

    @Override
    @Transactional
    public TransferResponse transfer(TransferInterbankRequest request) {
        
        // Validar que el monto sea mayor a cero
        if(request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Transfer amount must be greater than zero");
        }

        Account from = repository.findByNumber(request.getAccountFrom().getNumber())
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        Account to = repository.findByExternalNumber(request.getAccountTo().getNumber())
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        BigDecimal debitAmount = request.getAmount();

        if(!from.getCurrency().equals(request.getCurrencyType())) {
          debitAmount = amountConverterHelper.convert(request.getAmount(), request.getCurrencyType().name(), from.getCurrency().name());
        }

        from.debit(debitAmount);

        BigDecimal creditAmount = request.getAmount();

        if(!to.getCurrency().equals(request.getCurrencyType())) {
          creditAmount = amountConverterHelper.convert(creditAmount, request.getCurrencyType().name(), to.getCurrency().name());
        }

        BigDecimal rate = amountConverterHelper.getRate(request.getCurrencyType().name(), from.getCurrency().name());

        to.credit(creditAmount);

        repository.saveAll(Arrays.asList(from, to));

        return toResponse(from, to, request, rate);
    }

    private TransferResponse toResponse(Account from, Account to, TransferInterbankRequest request, BigDecimal rate) {
      TransferAccountResponse fromAccount = TransferAccountResponse.builder()
          .name(from.getName())
          .number(from.getNumber())
          .externalNumber(from.getExternalNumber())
          .currency(from.getCurrency())
          .build();

      TransferAccountResponse toAccount = TransferAccountResponse.builder()
          .name(to.getName())
          .number(to.getNumber())
          .externalNumber(to.getExternalNumber())
          .currency(to.getCurrency())
          .build();

      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
      String formattedDateTime = LocalDateTime.now().format(formatter);

      return TransferResponse.builder()
          .transferId(UUID.randomUUID().toString())
          .accountFrom(fromAccount)
          .accountTo(toAccount)
          .amount(request.getAmount())
          .currencyType(request.getCurrencyType())
          .rate(rate)
          .status("SUCCESSFUL")
          .operationDate(formattedDateTime)
          .build();
    }
}
