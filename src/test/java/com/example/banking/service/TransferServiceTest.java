package com.example.banking.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import com.example.banking.dto.TransferResponse;
import com.example.banking.entity.Account;
import com.example.banking.entity.User;
import com.example.banking.exception.ApiException;
import com.example.banking.repository.AccountRepository;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TransferServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Test
    void transferMovesMoneyBetweenAccounts() {
        TransferService service = new TransferService(accountRepository);
        Account from = account(1L, 1L, "100.00");
        Account to = account(2L, 2L, "50.00");
        when(accountRepository.findByUserIdForUpdate(1L)).thenReturn(Optional.of(from));
        when(accountRepository.findByUserIdForUpdate(2L)).thenReturn(Optional.of(to));

        TransferResponse response = service.transfer(1L, 2L, new BigDecimal("25.50"));

        assertEquals(new BigDecimal("74.50"), from.getBalance());
        assertEquals(new BigDecimal("75.50"), to.getBalance());
        assertEquals(new BigDecimal("25.50"), response.getValue());
    }

    @Test
    void transferRejectsInsufficientFunds() {
        TransferService service = new TransferService(accountRepository);
        Account from = account(1L, 1L, "10.00");
        Account to = account(2L, 2L, "50.00");
        when(accountRepository.findByUserIdForUpdate(1L)).thenReturn(Optional.of(from));
        when(accountRepository.findByUserIdForUpdate(2L)).thenReturn(Optional.of(to));

        assertThrows(ApiException.class, () -> service.transfer(1L, 2L, new BigDecimal("10.01")));
        assertEquals(new BigDecimal("10.00"), from.getBalance());
        assertEquals(new BigDecimal("50.00"), to.getBalance());
    }

    @Test
    void transferRejectsSameUser() {
        TransferService service = new TransferService(accountRepository);

        assertThrows(ApiException.class, () -> service.transfer(1L, 1L, new BigDecimal("1.00")));
    }

    private Account account(Long accountId, Long userId, String balance) {
        User user = new User();
        user.setId(userId);
        Account account = new Account();
        account.setId(accountId);
        account.setUser(user);
        account.setBalance(new BigDecimal(balance));
        account.setInitialBalance(new BigDecimal(balance));
        return account;
    }
}
