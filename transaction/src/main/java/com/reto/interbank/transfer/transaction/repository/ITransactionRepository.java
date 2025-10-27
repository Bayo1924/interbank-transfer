package com.reto.interbank.transfer.transaction.repository;

import com.reto.interbank.transfer.transaction.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ITransactionRepository extends JpaRepository<Transaction, String> {
    Optional<Transaction> findByTransferId(String transferId);
}
