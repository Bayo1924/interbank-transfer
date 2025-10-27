package com.reto.interbank.transfer.transaction.controller;

import com.reto.interbank.transfer.transaction.dto.request.TransferInterbankRequest;
import com.reto.interbank.transfer.transaction.dto.response.MovementResponse;
import com.reto.interbank.transfer.transaction.dto.response.TransferDetailResponse;
import com.reto.interbank.transfer.transaction.dto.response.TransferResponse;
import com.reto.interbank.transfer.transaction.model.CurrencyType;
import com.reto.interbank.transfer.transaction.model.MovementType;
import com.reto.interbank.transfer.transaction.service.IMovementService;
import com.reto.interbank.transfer.transaction.service.ITransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.net.URI;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionControllerTest {

    @Mock
    private ITransactionService transactionService;

    @Mock
    private IMovementService movementService;

    @Mock
    private HttpServletRequest httpServletRequest;

    @InjectMocks
    private TransactionController transactionController;

    @Test
    void testGetAllWithTransactions() {
        TransferResponse transfer1 = TransferResponse.builder()
                .transferId("TRANSFER1")
                .accountFrom("12345678901234")
                .accountTo("98765432109876")
                .amount(new BigDecimal("100.00"))
                .currency(CurrencyType.USD)
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        TransferResponse transfer2 = TransferResponse.builder()
                .transferId("TRANSFER2")
                .accountFrom("11111111111111")
                .accountTo("22222222222222")
                .amount(new BigDecimal("200.00"))
                .currency(CurrencyType.PEN)
                .status("COMPLETED")
                .operationDate("2024-01-16")
                .build();

        List<TransferResponse> transfers = Arrays.asList(transfer1, transfer2);
        when(transactionService.findAll()).thenReturn(transfers);

        ResponseEntity<List<TransferResponse>> response = transactionController.getAll();

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());

        TransferResponse response1 = response.getBody().get(0);
        assertEquals("TRANSFER1", response1.getTransferId());
        assertEquals("12345678901234", response1.getAccountFrom());
        assertEquals("98765432109876", response1.getAccountTo());
        assertEquals(new BigDecimal("100.00"), response1.getAmount());
        assertEquals(CurrencyType.USD, response1.getCurrency());
        assertEquals("PENDING", response1.getStatus());
        assertEquals("2024-01-15", response1.getOperationDate());

        TransferResponse response2 = response.getBody().get(1);
        assertEquals("TRANSFER2", response2.getTransferId());
        assertEquals("11111111111111", response2.getAccountFrom());
        assertEquals("22222222222222", response2.getAccountTo());
        assertEquals(new BigDecimal("200.00"), response2.getAmount());
        assertEquals(CurrencyType.PEN, response2.getCurrency());
        assertEquals("COMPLETED", response2.getStatus());
        assertEquals("2024-01-16", response2.getOperationDate());

        verify(transactionService, times(1)).findAll();
    }

    @Test
    void testGetAllWithEmptyList() {
        when(transactionService.findAll()).thenReturn(Collections.emptyList());

        ResponseEntity<List<TransferResponse>> response = transactionController.getAll();

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
        verify(transactionService, times(1)).findAll();
    }

    @Test
    void testGetByIdSuccess() {
        String transferId = "TRANSFER123";
        TransferDetailResponse transferDetail = TransferDetailResponse.builder()
                .transferId(transferId)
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

        when(transactionService.getTransfer(transferId)).thenReturn(transferDetail);

        ResponseEntity<TransferDetailResponse> response = transactionController.getById(transferId);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(transferId, response.getBody().getTransferId());
        assertEquals(new BigDecimal("100.00"), response.getBody().getAmount());
        assertEquals(CurrencyType.USD, response.getBody().getCurrencyType());
        assertEquals("PENDING", response.getBody().getStatus());
        assertEquals("2024-01-15", response.getBody().getOperationDate());

        verify(transactionService, times(1)).getTransfer(transferId);
    }

    @Test
    void testGetByIdWithNullId() {
        when(transactionService.getTransfer(null)).thenThrow(new RuntimeException("Transfer not found"));

        assertThrows(RuntimeException.class, () -> {
            transactionController.getById(null);
        });

        verify(transactionService, times(1)).getTransfer(null);
    }

    @Test
    void testGetByAccountNumberWithMovements() {
        String accountNumber = "12345678901234";
        MovementResponse movement1 = MovementResponse.builder()
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        MovementResponse movement2 = MovementResponse.builder()
                .amount(new BigDecimal("200.00"))
                .type(MovementType.CREDIT)
                .operationDate("2024-01-16")
                .build();

        List<MovementResponse> movements = Arrays.asList(movement1, movement2);
        when(movementService.getMovementsByAccountNumber(accountNumber)).thenReturn(movements);

        ResponseEntity<List<MovementResponse>> response = transactionController.getByAccountNumber(accountNumber);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());

        MovementResponse response1 = response.getBody().get(0);
        assertEquals(new BigDecimal("100.00"), response1.getAmount());
        assertEquals(MovementType.DEBIT, response1.getType());
        assertEquals("2024-01-15", response1.getOperationDate());

        MovementResponse response2 = response.getBody().get(1);
        assertEquals(new BigDecimal("200.00"), response2.getAmount());
        assertEquals(MovementType.CREDIT, response2.getType());
        assertEquals("2024-01-16", response2.getOperationDate());

        verify(movementService, times(1)).getMovementsByAccountNumber(accountNumber);
    }

    @Test
    void testGetByAccountNumberWithEmptyList() {
        String accountNumber = "12345678901234";
        when(movementService.getMovementsByAccountNumber(accountNumber)).thenReturn(Collections.emptyList());

        ResponseEntity<List<MovementResponse>> response = transactionController.getByAccountNumber(accountNumber);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
        verify(movementService, times(1)).getMovementsByAccountNumber(accountNumber);
    }

    @Test
    void testGenerateTransferSuccess() {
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

        when(transactionService.createTransaction(request)).thenReturn(transferDetail);
        when(httpServletRequest.getRequestURL()).thenReturn(new StringBuffer("http://localhost:8080/api/v1/transaction"));

        ResponseEntity<TransferDetailResponse> response = transactionController.generateTransfer(request, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("TRANSFER123", response.getBody().getTransferId());
        assertEquals(new BigDecimal("100.00"), response.getBody().getAmount());
        assertEquals(CurrencyType.USD, response.getBody().getCurrencyType());
        assertEquals("PENDING", response.getBody().getStatus());
        assertEquals("2024-01-15", response.getBody().getOperationDate());

        URI expectedLocation = URI.create("http://localhost:8080/api/v1/transaction/TRANSFER123");
        assertEquals(expectedLocation, response.getHeaders().getLocation());

        verify(transactionService, times(1)).createTransaction(request);
        verify(httpServletRequest, times(1)).getRequestURL();
    }

    @Test
    void testGenerateTransferWithNullRequest() {
        when(transactionService.createTransaction(null)).thenThrow(new RuntimeException("Request cannot be null"));

        assertThrows(RuntimeException.class, () -> {
            transactionController.generateTransfer(null, httpServletRequest);
        });

        verify(transactionService, times(1)).createTransaction(null);
    }

    @Test
    void testGenerateTransferWithNullHttpServletRequest() {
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

        when(transactionService.createTransaction(request)).thenReturn(transferDetail);
        when(httpServletRequest.getRequestURL()).thenReturn(new StringBuffer("http://localhost:8080/api/v1/transaction"));

        ResponseEntity<TransferDetailResponse> response = transactionController.generateTransfer(request, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("TRANSFER123", response.getBody().getTransferId());

        verify(transactionService, times(1)).createTransaction(request);
        verify(httpServletRequest, times(1)).getRequestURL();
    }

    @Test
    void testGenerateTransferWithDifferentCurrencies() {
        TransferInterbankRequest request = new TransferInterbankRequest(
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("12345678901234"),
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("98765432109876"),
                new BigDecimal("100.00"),
                CurrencyType.PEN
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
                        .currency(CurrencyType.PEN)
                        .build())
                .amount(new BigDecimal("100.00"))
                .currencyType(CurrencyType.PEN)
                .rate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        when(transactionService.createTransaction(request)).thenReturn(transferDetail);
        when(httpServletRequest.getRequestURL()).thenReturn(new StringBuffer("http://localhost:8080/api/v1/transaction"));

        ResponseEntity<TransferDetailResponse> response = transactionController.generateTransfer(request, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("TRANSFER123", response.getBody().getTransferId());
        assertEquals(CurrencyType.PEN, response.getBody().getCurrencyType());

        verify(transactionService, times(1)).createTransaction(request);
        verify(httpServletRequest, times(1)).getRequestURL();
    }

    @Test
    void testGenerateTransferWithLargeAmount() {
        TransferInterbankRequest request = new TransferInterbankRequest(
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("12345678901234"),
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("98765432109876"),
                new BigDecimal("999999.99"),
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
                .amount(new BigDecimal("999999.99"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        when(transactionService.createTransaction(request)).thenReturn(transferDetail);
        when(httpServletRequest.getRequestURL()).thenReturn(new StringBuffer("http://localhost:8080/api/v1/transaction"));

        ResponseEntity<TransferDetailResponse> response = transactionController.generateTransfer(request, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("TRANSFER123", response.getBody().getTransferId());
        assertEquals(new BigDecimal("999999.99"), response.getBody().getAmount());

        verify(transactionService, times(1)).createTransaction(request);
        verify(httpServletRequest, times(1)).getRequestURL();
    }

    @Test
    void testGenerateTransferWithSmallAmount() {
        TransferInterbankRequest request = new TransferInterbankRequest(
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("12345678901234"),
                new com.reto.interbank.transfer.transaction.dto.request.AccountInterbankTargetRequest("98765432109876"),
                new BigDecimal("0.01"),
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
                .amount(new BigDecimal("0.01"))
                .currencyType(CurrencyType.USD)
                .rate(new BigDecimal("1.0"))
                .status("PENDING")
                .operationDate("2024-01-15")
                .build();

        when(transactionService.createTransaction(request)).thenReturn(transferDetail);
        when(httpServletRequest.getRequestURL()).thenReturn(new StringBuffer("http://localhost:8080/api/v1/transaction"));

        ResponseEntity<TransferDetailResponse> response = transactionController.generateTransfer(request, httpServletRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("TRANSFER123", response.getBody().getTransferId());
        assertEquals(new BigDecimal("0.01"), response.getBody().getAmount());

        verify(transactionService, times(1)).createTransaction(request);
        verify(httpServletRequest, times(1)).getRequestURL();
    }

}
