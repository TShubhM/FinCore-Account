package com.FinCore.services;

import com.FinCore.entity.Account;
import com.FinCore.repos.AccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {
    @Autowired
    private AccountRepo repo;

    public Account createAccount(Account account) {
        Account savedAccount = repo.save(account);
        return savedAccount;
    }

    public Account updateAccount(Account account) {
        Account existingAccount = repo.findById(account.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not Found"));
        existingAccount.setAccountStatus(account.getAccountStatus());
        existingAccount.setAccountType(account.getAccountType());
        return repo.save(existingAccount);
    }

    public List<Account> getAllAccounts() {
        List<Account> accountList = repo.findAll();
        return accountList;
    }

    public Account getAccountById(Long accountId) {
        return repo.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    public String deleteAccountById(long accountId) {
        repo.deleteById(accountId);
        return "Account with " + accountId + " deleted successfully.";

    }

}
