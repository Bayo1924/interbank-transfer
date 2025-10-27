package com.reto.interbank.transfer.account.controller;

import com.reto.interbank.transfer.account.dto.request.transaction.AccountInterbankTargetRequest;
import com.reto.interbank.transfer.account.dto.request.transaction.TransferInterbankRequest;
import com.reto.interbank.transfer.account.dto.response.transfer.TransferResponse;
import com.reto.interbank.transfer.account.model.CurrencyType;
import com.reto.interbank.transfer.account.service.ITransferService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransferControllerTest {

    @Mock
    private ITransferService transferService;

    @InjectMocks
    private TransferController transferController;

    private TransferInterbankRequest transferRequest;

    @BeforeEach
    void setUp() {
        AccountInterbankTargetRequest accountFrom = new AccountInterbankTargetRequest();
        accountFrom.setNumber("12345678901234");

        AccountInterbankTargetRequest accountTo = new AccountInterbankTargetRequest();
        accountTo.setNumber("0019876543210987001");

        transferRequest = new TransferInterbankRequest();
        transferRequest.setAccountFrom(accountFrom);
        transferRequest.setAccountTo(accountTo);
        transferRequest.setAmount(new BigDecimal("100.00"));
        transferRequest.setCurrencyType(CurrencyType.USD);
    }

    @Test
    @DisplayName("Create transfer should return transfer response")
    void createTransferShouldReturnTransferResponse() {
        TransferResponse expectedResponse = TransferResponse.builder()
                .transferId("transfer-123")
                .status("SUCCESSFUL")
                .build();
        
        when(transferService.transfer(any(TransferInterbankRequest.class))).thenReturn(expectedResponse);

        ResponseEntity<?> response = transferController.createTransfer(transferRequest);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isInstanceOf(TransferResponse.class);
        TransferResponse responseBody = (TransferResponse) response.getBody();
        assertThat(responseBody.getTransferId()).isEqualTo("transfer-123");
        assertThat(responseBody.getStatus()).isEqualTo("SUCCESSFUL");
    }
}
