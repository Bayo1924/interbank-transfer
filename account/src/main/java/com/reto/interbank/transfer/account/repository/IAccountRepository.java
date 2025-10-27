package com.reto.interbank.transfer.account.repository;

import com.reto.interbank.transfer.account.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IAccountRepository extends JpaRepository<Account, String> {
    Optional<Account> findByNumber(String number);
    Optional<Account> findByExternalNumber(String externalNumber);
}
