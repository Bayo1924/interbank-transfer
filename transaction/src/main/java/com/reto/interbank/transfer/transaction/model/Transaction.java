package com.reto.interbank.transfer.transaction.model;

import javax.persistence.*;

import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    private String id;
    private String transferId;
    private String accountFrom;
    private String accountTo;
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private CurrencyType currency;
    private BigDecimal exchangeRate;
    private String transactionType;
    private String status;

    private String operationDate;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @PrePersist
    private void prePersist() {
        if (id == null) {
            id = UUID.randomUUID().toString();
        }
    }
}