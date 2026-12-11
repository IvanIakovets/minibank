package ru.minibank.account.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.minibank.account.model.Account;
import ru.minibank.account.repository.AccountRepository;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountService accountService;

    @Test
    void createAccount_shouldSaveAccountWithGeneratedNumber() {
        Long userId = 1L;
        Account account = new Account();
        account.setUserId(userId);
        account.setAccountNumber("12345678901234567890");
        account.setBalance(BigDecimal.ZERO);

        when(accountRepository.save(any(Account.class))).thenReturn(account);

        Account created = accountService.createAccount(userId);

        assertThat(created.getUserId()).isEqualTo(userId);
        assertThat(created.getAccountNumber()).hasSize(20);
        assertThat(created.getBalance()).isEqualTo(BigDecimal.ZERO);
        verify(accountRepository, times(1)).save(any(Account.class));
    }

    @Test
    void getAccountById_shouldReturnAccount() {
        Account account = new Account();
        account.setId(1L);
        account.setAccountNumber("12345678901234567890");

        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));

        Account found = accountService.getAccountById(1L);

        assertThat(found).isEqualTo(account);
    }
}