package com.FinCore.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
@Data
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long accountId;
    private String accountNumber; //Generate unique account number
    private long customerId;  //Link account with customer

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    private BigDecimal balance;
    private String currency;

    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus;

}
