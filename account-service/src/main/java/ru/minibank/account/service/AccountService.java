package ru.minibank.account.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.minibank.account.model.Account;
import ru.minibank.account.repository.AccountRepository;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;

    public Account createAccount(Long userId) {
        Account account = new Account();
        account.setUserId(userId);
        account.setAccountNumber(generateAccountNumber());
        account.setBalance(java.math.BigDecimal.ZERO);
        return accountRepository.save(account);
    }

    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    public List<Account> getAccountsByUserId(Long userId) {
        return accountRepository.findByUserId(userId);
    }

    public Account updateAccount(Long id, Account updatedAccount) {
        Account account = getAccountById(id);
        account.setBalance(updatedAccount.getBalance());
        return accountRepository.save(account);
    }

    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }

    private String generateAccountNumber() {
        // Генерация 20-значного номера (упрощенно)
        return String.format("%020d", new Random().nextLong() & Long.MAX_VALUE);
    }
}