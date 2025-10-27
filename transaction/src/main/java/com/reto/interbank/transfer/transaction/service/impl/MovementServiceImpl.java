package com.reto.interbank.transfer.transaction.service.impl;

import com.reto.interbank.transfer.transaction.dto.response.MovementResponse;
import com.reto.interbank.transfer.transaction.model.Movement;
import com.reto.interbank.transfer.transaction.repository.IMovementRepository;
import com.reto.interbank.transfer.transaction.service.IMovementService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class MovementServiceImpl implements IMovementService {

    private final IMovementRepository movementRepository;

    @Override
    @Transactional(readOnly = true)
    public List<MovementResponse> getMovementsByAccountNumber(String number) {
        return movementRepository.findByNumber(number)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private MovementResponse toResponse(Movement movement) {
        return MovementResponse.builder()
                .amount(movement.getAmount())
                .type(movement.getType())
                .operationDate(movement.getOperationDate())
                .build();
    }
}
