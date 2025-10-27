package com.reto.interbank.transfer.transaction.repository;

import com.reto.interbank.transfer.transaction.model.Movement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IMovementRepository extends JpaRepository<Movement, String> {
    List<Movement> findByNumber(String number);
}
