package com.reto.interbank.transfer.transaction.service;

import com.reto.interbank.transfer.transaction.dto.response.MovementResponse;

import java.util.List;

public interface IMovementService {
    List<MovementResponse> getMovementsByAccountNumber(String number);
}
