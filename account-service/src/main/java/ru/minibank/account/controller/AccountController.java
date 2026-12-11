package ru.minibank.account.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ru.minibank.account.feature.FeatureToggleService;
import ru.minibank.account.model.Account;
import ru.minibank.account.service.AccountService;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;
    private final FeatureToggleService featureToggleService;

    @PostMapping("/{userId}")
    public Account create(@PathVariable Long userId) {
        if (!featureToggleService.isAccountCreateEnabled()) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Feature disabled");
        }
        return accountService.createAccount(userId);
    }

    @GetMapping("/{id}")
    public Account getById(@PathVariable Long id) {
        return accountService.getAccountById(id);
    }

    @GetMapping("/user/{userId}")
    public List<Account> getByUserId(@PathVariable Long userId) {
        return accountService.getAccountsByUserId(userId);
    }

    @PutMapping("/{id}")
    public Account update(@PathVariable Long id, @RequestBody Account account) {
        if (!featureToggleService.isAccountUpdateEnabled()) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Feature disabled");
        }
        return accountService.updateAccount(id, account);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        accountService.deleteAccount(id);
    }
}