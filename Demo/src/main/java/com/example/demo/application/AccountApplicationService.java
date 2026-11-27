package com.example.demo.application;

import com.example.demo.domain.model.Account;
import com.example.demo.domain.repository.AccountRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AccountApplicationService {

    private final AccountRepository accountRepository;

    public AccountApplicationService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(Account account) {
        // Here you might add pre-persistence logic or delegate to domain methods
        return accountRepository.save(account);
    }

    public Optional<Account> getAccount(Long id) {
        // Here you might add post-retrieval logic or delegate to domain methods
        return accountRepository.findById(id);
    }
}