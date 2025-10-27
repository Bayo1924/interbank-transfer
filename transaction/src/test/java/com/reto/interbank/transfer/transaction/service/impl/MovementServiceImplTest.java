package com.reto.interbank.transfer.transaction.service.impl;

import com.reto.interbank.transfer.transaction.dto.response.MovementResponse;
import com.reto.interbank.transfer.transaction.model.Movement;
import com.reto.interbank.transfer.transaction.model.MovementType;
import com.reto.interbank.transfer.transaction.repository.IMovementRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MovementServiceImplTest {

    @Mock
    private IMovementRepository movementRepository;

    @InjectMocks
    private MovementServiceImpl movementService;

    @Test
    void testGetMovementsByAccountNumberWithMovements() {
        String accountNumber = "12345678901234";
        
        Movement movement1 = Movement.builder()
                .id("movement1")
                .number(accountNumber)
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        Movement movement2 = Movement.builder()
                .id("movement2")
                .number(accountNumber)
                .amount(new BigDecimal("200.00"))
                .type(MovementType.CREDIT)
                .operationDate("2024-01-16")
                .build();

        List<Movement> movements = Arrays.asList(movement1, movement2);
        when(movementRepository.findByNumber(accountNumber)).thenReturn(movements);

        List<MovementResponse> result = movementService.getMovementsByAccountNumber(accountNumber);

        assertNotNull(result);
        assertEquals(2, result.size());

        MovementResponse response1 = result.get(0);
        assertEquals(new BigDecimal("100.00"), response1.getAmount());
        assertEquals(MovementType.DEBIT, response1.getType());
        assertEquals("2024-01-15", response1.getOperationDate());

        MovementResponse response2 = result.get(1);
        assertEquals(new BigDecimal("200.00"), response2.getAmount());
        assertEquals(MovementType.CREDIT, response2.getType());
        assertEquals("2024-01-16", response2.getOperationDate());

        verify(movementRepository, times(1)).findByNumber(accountNumber);
    }

    @Test
    void testGetMovementsByAccountNumberWithEmptyList() {
        String accountNumber = "12345678901234";
        when(movementRepository.findByNumber(accountNumber)).thenReturn(Collections.emptyList());

        List<MovementResponse> result = movementService.getMovementsByAccountNumber(accountNumber);

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(movementRepository, times(1)).findByNumber(accountNumber);
    }

    @Test
    void testGetMovementsByAccountNumberWithNullValues() {
        String accountNumber = "12345678901234";
        
        Movement movement = Movement.builder()
                .id("movement1")
                .number(accountNumber)
                .amount(null)
                .type(null)
                .operationDate(null)
                .build();

        List<Movement> movements = Collections.singletonList(movement);
        when(movementRepository.findByNumber(accountNumber)).thenReturn(movements);

        List<MovementResponse> result = movementService.getMovementsByAccountNumber(accountNumber);

        assertNotNull(result);
        assertEquals(1, result.size());
        
        MovementResponse response = result.get(0);
        assertNull(response.getAmount());
        assertNull(response.getType());
        assertNull(response.getOperationDate());

        verify(movementRepository, times(1)).findByNumber(accountNumber);
    }

    @Test
    void testGetMovementsByAccountNumberWithDifferentTypes() {
        String accountNumber = "12345678901234";
        
        Movement debitMovement = Movement.builder()
                .id("debit1")
                .number(accountNumber)
                .amount(new BigDecimal("50.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        Movement creditMovement = Movement.builder()
                .id("credit1")
                .number(accountNumber)
                .amount(new BigDecimal("75.00"))
                .type(MovementType.CREDIT)
                .operationDate("2024-01-16")
                .build();

        List<Movement> movements = Arrays.asList(debitMovement, creditMovement);
        when(movementRepository.findByNumber(accountNumber)).thenReturn(movements);

        List<MovementResponse> result = movementService.getMovementsByAccountNumber(accountNumber);

        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals(MovementType.DEBIT, result.get(0).getType());
        assertEquals(MovementType.CREDIT, result.get(1).getType());

        verify(movementRepository, times(1)).findByNumber(accountNumber);
    }

    @Test
    void testGetMovementsByAccountNumberWithDifferentAmounts() {
        String accountNumber = "12345678901234";
        
        Movement smallAmount = Movement.builder()
                .id("small1")
                .number(accountNumber)
                .amount(new BigDecimal("0.01"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-15")
                .build();

        Movement largeAmount = Movement.builder()
                .id("large1")
                .number(accountNumber)
                .amount(new BigDecimal("999999.99"))
                .type(MovementType.CREDIT)
                .operationDate("2024-01-16")
                .build();

        List<Movement> movements = Arrays.asList(smallAmount, largeAmount);
        when(movementRepository.findByNumber(accountNumber)).thenReturn(movements);

        List<MovementResponse> result = movementService.getMovementsByAccountNumber(accountNumber);

        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals(new BigDecimal("0.01"), result.get(0).getAmount());
        assertEquals(new BigDecimal("999999.99"), result.get(1).getAmount());

        verify(movementRepository, times(1)).findByNumber(accountNumber);
    }

    @Test
    void testGetMovementsByAccountNumberWithDifferentDates() {
        String accountNumber = "12345678901234";
        
        Movement movement1 = Movement.builder()
                .id("movement1")
                .number(accountNumber)
                .amount(new BigDecimal("100.00"))
                .type(MovementType.DEBIT)
                .operationDate("2024-01-01")
                .build();

        Movement movement2 = Movement.builder()
                .id("movement2")
                .number(accountNumber)
                .amount(new BigDecimal("200.00"))
                .type(MovementType.CREDIT)
                .operationDate("2024-12-31")
                .build();

        List<Movement> movements = Arrays.asList(movement1, movement2);
        when(movementRepository.findByNumber(accountNumber)).thenReturn(movements);

        List<MovementResponse> result = movementService.getMovementsByAccountNumber(accountNumber);

        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals("2024-01-01", result.get(0).getOperationDate());
        assertEquals("2024-12-31", result.get(1).getOperationDate());

        verify(movementRepository, times(1)).findByNumber(accountNumber);
    }

    @Test
    void testGetMovementsByAccountNumberWithNullAccountNumber() {
        when(movementRepository.findByNumber(null)).thenReturn(Collections.emptyList());

        List<MovementResponse> result = movementService.getMovementsByAccountNumber(null);

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(movementRepository, times(1)).findByNumber(null);
    }

    @Test
    void testGetMovementsByAccountNumberWithEmptyAccountNumber() {
        String emptyAccountNumber = "";
        when(movementRepository.findByNumber(emptyAccountNumber)).thenReturn(Collections.emptyList());

        List<MovementResponse> result = movementService.getMovementsByAccountNumber(emptyAccountNumber);

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(movementRepository, times(1)).findByNumber(emptyAccountNumber);
    }

    @Test
    void testGetMovementsByAccountNumberRepositoryException() {
        String accountNumber = "12345678901234";
        when(movementRepository.findByNumber(accountNumber)).thenThrow(new RuntimeException("Database error"));

        assertThrows(RuntimeException.class, () -> {
            movementService.getMovementsByAccountNumber(accountNumber);
        });

        verify(movementRepository, times(1)).findByNumber(accountNumber);
    }

    @Test
    void testToResponseMethod() {
        Movement movement = Movement.builder()
                .id("test-movement")
                .number("12345678901234")
                .amount(new BigDecimal("150.75"))
                .type(MovementType.CREDIT)
                .operationDate("2024-01-15")
                .build();

        when(movementRepository.findByNumber("12345678901234")).thenReturn(Collections.singletonList(movement));

        List<MovementResponse> result = movementService.getMovementsByAccountNumber("12345678901234");

        assertNotNull(result);
        assertEquals(1, result.size());
        
        MovementResponse response = result.get(0);
        assertEquals(new BigDecimal("150.75"), response.getAmount());
        assertEquals(MovementType.CREDIT, response.getType());
        assertEquals("2024-01-15", response.getOperationDate());
    }

}
