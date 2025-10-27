package com.reto.interbank.transfer.transaction.service.impl;

import com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest;
import com.reto.interbank.transfer.transaction.dto.request.TransferInterbankRequest;
import com.reto.interbank.transfer.transaction.dto.response.AccountResponse;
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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceImplTest {

    @Mock
    private IAccountClient accountClient;

    @Mock
    private ITransactionRepository transactionRepository;

    @Mock
    private IMovementRepository movementRepository;

    @Mock
    private AmountConverterHelper amountConverterHelper;

    @InjectMocks
    private TransactionServiceImpl transactionService;

    @Test
    void testFindAllWithTransactions() {
        Transaction transaction1 = Transaction.builder()
                .id("trans1")
                .transferId("TRANSFER1")
                .accountFrom("12345678901234")
                .accountTo("98765432109876")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        Transaction transaction2 = Transaction.builder()
                .id("trans2")
                .transferId("TRANSFER2")
                .accountFrom("11111111111111")
                .accountTo("22222222222222")
                .amount(new BigDecimal("200.00"))
                .currency(CurrencyType.PEN)
                .status("COMPLETED")
                .operationDate("2024-01-16")
                .build();

        List<Transaction> transactions = Arrays.asList(transaction1, transaction2);
        when(transactionRepository.findAll()).thenReturn(transactions);

        List<TransferResponse> result = transactionService.findAll();

        assertNotNull(result);
        assertEquals(2, result.size());

        TransferResponse response1 = result.get(0);
        assertEquals("TRANSFER1", response1.getTransferId());
        assertEquals("12345678901234", response1.getAccountFrom());
        assertEquals("98765432109876", response1.getAccountTo());
        assertEquals(new BigDecimal("100.00"), response1.getAmount());
        assertEquals(CurrencyType.USD, response1.getCurrency());
        assertEquals("PENDING", response1.getStatus());
        assertEquals("2024-01-15", response1.getOperationDate());

        TransferResponse response2 = result.get(1);
        assertEquals("TRANSFER2", response2.getTransferId());
        assertEquals("11111111111111", response2.getAccountFrom());
        assertEquals("22222222222222", response2.getAccountTo());
        assertEquals(new BigDecimal("200.00"), response2.getAmount());
        assertEquals(CurrencyType.PEN, response2.getCurrency());
        assertEquals("COMPLETED", response2.getStatus());
        assertEquals("2024-01-16", response2.getOperationDate());

        verify(transactionRepository, times(1)).findAll();
    }

    @Test
    void testFindAllWithEmptyList() {
        when(transactionRepository.findAll()).thenReturn(Collections.emptyList());

        List<TransferResponse> result = transactionService.findAll();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(transactionRepository, times(1)).findAll();
    }

    @Test
    void testGetTransferSuccess() {
        String transferId = "TRANSFER123";
        Transaction transaction = Transaction.builder()
                .id("trans1")
                .transferId(transferId)
                .accountFrom("12345678901234")
                .accountTo("98765432109876")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .exchangeRate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        AccountResponse fromAccount = AccountResponse.builder()
                .id("acc1")
                .name("John Doe")
                .number("12345678901234")
                .externalNumber("EXT123456")
                .balance(new BigDecimal("1000.00"))
                .currency(CurrencyType.USD)
                .build();

        AccountResponse toAccount = AccountResponse.builder()
                .id("acc2")
                .name("Jane Smith")
                .number("98765432109876")
                .externalNumber("EXT987654")
                .balance(new BigDecimal("2000.00"))
                .currency(CurrencyType.USD)
                .build();

        when(transactionRepository.findByTransferId(transferId)).thenReturn(Optional.of(transaction));
        when(accountClient.getAccount("12345678901234")).thenReturn(ResponseEntity.ok(fromAccount));
        when(accountClient.getAccount("98765432109876")).thenReturn(ResponseEntity.ok(toAccount));

        TransferDetailResponse result = transactionService.getTransfer(transferId);

        assertNotNull(result);
        assertEquals(transferId, result.getTransferId());
        assertEquals(new BigDecimal("100.00"), result.getAmount());
        assertEquals(CurrencyType.USD, result.getCurrencyType());
        assertEquals(new BigDecimal("1.0"), result.getRate());
        assertEquals("PENDING", result.getStatus());
        assertEquals("2024-01-15", result.getOperationDate());

        assertEquals("John Doe", result.getAccountFrom().getName());
        assertEquals("12345678901234", result.getAccountFrom().getNumber());
        assertEquals("EXT123456", result.getAccountFrom().getExternalNumber());
        assertEquals(CurrencyType.USD, result.getAccountFrom().getCurrency());

        assertEquals("Jane Smith", result.getAccountTo().getName());
        assertEquals("98765432109876", result.getAccountTo().getNumber());
        assertEquals("EXT987654", result.getAccountTo().getExternalNumber());
        assertEquals(CurrencyType.USD, result.getAccountTo().getCurrency());

        verify(transactionRepository, times(1)).findByTransferId(transferId);
        verify(accountClient, times(1)).getAccount("12345678901234");
        verify(accountClient, times(1)).getAccount("98765432109876");
    }

    @Test
    void testGetTransferNotFound() {
        String transferId = "NONEXISTENT";
        when(transactionRepository.findByTransferId(transferId)).thenReturn(Optional.empty());

        assertThrows(FailedTransferException.class, () -> {
            transactionService.getTransfer(transferId);
        });

        verify(transactionRepository, times(1)).findByTransferId(transferId);
        verify(accountClient, never()).getAccount(anyString());
    }

    @Test
    void testCreateTransactionSuccess() {
        TransferInterbankRequest request = new TransferInterbankRequest(
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("12345678901234"),
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("98765432109876"),
                new BigDecimal("100.00"),
                CurrencyType.USD
        );

        TransferDetailResponse transferDetail = TransferDetailResponse.builder()
                .transferId("TRANSFER123")
                .accountFrom(com.reto.interbank.transfer.transaction.dto.response.TransferAccountResponse.builder()
                        .name("John Doe")
                        .number("12345678901234")
                        .externalNumber("EXT123456")
                        .currency(CurrencyType.USD)
                        .build())
                .accountTo(com.reto.interbank.transfer.transaction.dto.response.TransferAccountResponse.builder()
                        .name("Jane Smith")
                        .number("98765432109876")
                        .externalNumber("EXT987654")
                        .currency(CurrencyType.USD)
                        .build())
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        ResponseEntity<TransferDetailResponse> response = ResponseEntity.ok(transferDetail);
        when(accountClient.createTransfer(request)).thenReturn(response);

        TransferDetailResponse result = transactionService.createTransaction(request);

        assertNotNull(result);
        assertEquals("TRANSFER123", result.getTransferId());
        assertEquals(new BigDecimal("100.00"), result.getAmount());
        assertEquals(CurrencyType.USD, result.getCurrencyType());
        assertEquals("PENDING", result.getStatus());

        verify(accountClient, times(1)).createTransfer(request);
        verify(movementRepository, times(1)).saveAll(anyList());
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }

    @Test
    void testCreateTransactionFailure() {
        TransferInterbankRequest request = new TransferInterbankRequest(
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("12345678901234"),
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("98765432109876"),
                new BigDecimal("100.00"),
                CurrencyType.USD
        );

        ResponseEntity<TransferDetailResponse> response = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        when(accountClient.createTransfer(request)).thenReturn(response);

        assertThrows(FailedTransferException.class, () -> {
            transactionService.createTransaction(request);
        });

        verify(accountClient, times(1)).createTransfer(request);
        verify(movementRepository, never()).saveAll(anyList());
        verify(transactionRepository, never()).save(any(Transaction.class));
    }

    @Test
    void testCreateTransactionWithCurrencyConversion() {
        TransferInterbankRequest request = new TransferInterbankRequest(
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("12345678901234"),
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("98765432109876"),
                new BigDecimal("100.00"),
                CurrencyType.USD
        );

        TransferDetailResponse transferDetail = TransferDetailResponse.builder()
                .transferId("TRANSFER123")
                .accountFrom(com.reto.interbank.transfer.transaction.dto.response.TransferAccountResponse.builder()
                        .name("John Doe")
                        .number("12345678901234")
                        .externalNumber("EXT123456")
                        .currency(CurrencyType.PEN)
                        .build())
                .accountTo(com.reto.interbank.transfer.transaction.dto.response.TransferAccountResponse.builder()
                        .name("Jane Smith")
                        .number("98765432109876")
                        .externalNumber("EXT987654")
                        .currency(CurrencyType.USD)
                        .build())
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("3.38"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        ResponseEntity<TransferDetailResponse> response = ResponseEntity.ok(transferDetail);
        when(accountClient.createTransfer(request)).thenReturn(response);
        when(amountConverterHelper.convert(any(BigDecimal.class), anyString(), anyString()))
                .thenReturn(new BigDecimal("338.00"));

        TransferDetailResponse result = transactionService.createTransaction(request);

        assertNotNull(result);
        assertEquals("TRANSFER123", result.getTransferId());

        verify(accountClient, times(1)).createTransfer(request);
        verify(amountConverterHelper, times(1)).convert(new BigDecimal("100.00"), "USD", "PEN");
        // Solo se llama una vez porque la cuenta destino es USD, no necesita conversión
        verify(movementRepository, times(1)).saveAll(anyList());
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }

    @Test
    void testFromResponseMethod() {
        TransferDetailResponse transferDetail = TransferDetailResponse.builder()
                .transferId("TRANSFER123")
                .accountFrom(com.reto.interbank.transfer.transaction.dto.response.TransferAccountResponse.builder()
                        .name("John Doe")
                        .number("12345678901234")
                        .externalNumber("EXT123456")
                        .currency(CurrencyType.USD)
                        .build())
                .accountTo(com.reto.interbank.transfer.transaction.dto.response.TransferAccountResponse.builder()
                        .name("Jane Smith")
                        .number("98765432109876")
                        .externalNumber("EXT987654")
                        .currency(CurrencyType.USD)
                        .build())
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        TransferInterbankRequest request = new TransferInterbankRequest(
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("12345678901234"),
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("98765432109876"),
                new BigDecimal("100.00"),
                CurrencyType.USD
        );

        ResponseEntity<TransferDetailResponse> response = ResponseEntity.ok(transferDetail);
        when(accountClient.createTransfer(request)).thenReturn(response);

        TransferDetailResponse result = transactionService.createTransaction(request);

        assertNotNull(result);
        assertEquals("TRANSFER123", result.getTransferId());
        assertEquals(new BigDecimal("100.00"), result.getAmount());
        assertEquals(CurrencyType.USD, result.getCurrencyType());
        assertEquals("PENDING", result.getStatus());
        assertEquals("2024-01-15", result.getOperationDate());
    }

    @Test
    void testCreateTransactionWithNullAccountInfo() {
        TransferInterbankRequest request = new TransferInterbankRequest(
                new AccountInterbankTargetRequest("12345678901234"),
                new AccountInterbankTargetRequest("98765432109876"),
                new BigDecimal("100.00"),
                CurrencyType.USD
        );

        TransferDetailResponse transferDetail = TransferDetailResponse.builder()
                .transferId("TRANSFER123")
                .accountFrom(null)
                .accountTo(null)
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        ResponseEntity<TransferDetailResponse> response = ResponseEntity.ok(transferDetail);
        when(accountClient.createTransfer(request)).thenReturn(response);

        assertThrows(FailedTransferException.class, () -> {
            transactionService.createTransaction(request);
        });
    }

    @Test
    void testCreateTransactionWithNullRequest() {
        assertThrows(FailedTransferException.class, () -> {
            transactionService.createTransaction(null);
        });
    }

    @Test
    void testCreateTransactionWithNullResponse() {
        TransferInterbankRequest request = new TransferInterbankRequest(
                new AccountInterbankTargetRequest("12345678901234"),
                new AccountInterbankTargetRequest("98765432109876"),
                BigDecimal.valueOf(100),
                CurrencyType.USD
        );

        ResponseEntity<TransferDetailResponse> response = ResponseEntity.ok(null);
        when(accountClient.createTransfer(request)).thenReturn(response);

        assertThrows(FailedTransferException.class, () -> {
            transactionService.createTransaction(request);
        });
    }

    @Test
    void testToResponseMethod() {
        Transaction transaction = Transaction.builder()
                .transferId("TEST123")
                .accountFrom("123456789")
                .accountTo("987654321")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        when(transactionRepository.findAll()).thenReturn(List.of(transaction));
        
        List<TransferResponse> responses = transactionService.findAll();
        assertNotNull(responses);
        assertFalse(responses.isEmpty());
        
        TransferResponse response = responses.get(0);
        assertEquals("TEST123", response.getTransferId());
        assertEquals("123456789", response.getAccountFrom());
        assertEquals("987654321", response.getAccountTo());
        assertEquals(new BigDecimal("100.00"), response.getAmount());
        assertEquals(CurrencyType.USD, response.getCurrency());
        assertEquals("PENDING", response.getStatus());
        assertEquals("2024-01-15", response.getOperationDate());
    }

}
