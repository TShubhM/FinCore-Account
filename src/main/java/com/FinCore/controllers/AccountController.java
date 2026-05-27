package com.FinCore.controllers;

import com.FinCore.entity.Account;
import com.FinCore.services.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")
public class AccountController {
    @Autowired
    private AccountService service;

    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createAccount(account));
    }

    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.status(HttpStatus.OK).body(service.getAllAccounts());
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<Account> getAccountById(@PathVariable long accountId) {
        return ResponseEntity.status(HttpStatus.FOUND).body(service.getAccountById(accountId));
    }

    @PutMapping
    public ResponseEntity<Account> updateAccountBy(@RequestBody Account account) {
        return ResponseEntity.status(HttpStatus.OK).body(service.updateAccount(account));
    }

    @DeleteMapping("/{accountId}")
    public ResponseEntity<String> deleteById(@PathVariable long accountId) {
        return ResponseEntity.status(HttpStatus.OK).body(service.deleteAccountById(accountId));
    }

}
