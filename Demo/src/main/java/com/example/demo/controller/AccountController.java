package com.example.demo.controller;

import com.example.demo.application.AccountApplicationService;
import com.example.demo.domain.model.Account;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountApplicationService accountApplicationService;

    public AccountController(AccountApplicationService accountApplicationService) {
        this.accountApplicationService = accountApplicationService;
    }

    @PostMapping
    public Account createAccount(@Valid @RequestBody Account account) {
        return accountApplicationService.createAccount(account);
    }

    @GetMapping("/{id}")
    public Account getAccount(@PathVariable Long id) {
        return accountApplicationService.getAccount(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }
}