package com.reto.interbank.transfer.account.model;

import com.reto.interbank.transfer.account.exception.InsufficientFoundsException;
import com.reto.interbank.transfer.account.exception.InvalidAmountException;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "accounts")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Account {

    @Id
    private String id;
    private String name;
    private BigDecimal balance;
    private CurrencyType currency;
    private String number;
    private String externalNumber;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @PrePersist
    private void prePersist() {
        id = UUID.randomUUID().toString();
    }

    public void debit(BigDecimal amount) {
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Debit amount must be greater than zero");
        }
        if(balance.compareTo(amount) <= 0) {
            throw new InsufficientFoundsException("Insufficient balance");
        }
        this.balance = balance.subtract(amount);
    }

    public void credit(BigDecimal amount) {
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Credit amount must be greater than zero");
        }
        this.balance = balance.add(amount);
    }
}
