package com.example.banking.service;

import com.example.banking.dto.TransferResponse;
import com.example.banking.entity.Account;
import com.example.banking.exception.ApiException;
import com.example.banking.repository.AccountRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransferService {

    private static final Logger log = LoggerFactory.getLogger(TransferService.class);

    private final AccountRepository accountRepository;

    public TransferService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public TransferResponse transfer(Long fromUserId, Long toUserId, BigDecimal value) {
        if (fromUserId.equals(toUserId)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Cannot transfer to the same user");
        }
        BigDecimal amount = normalize(value);
        List<Long> userIds = List.of(fromUserId, toUserId).stream().sorted().collect(Collectors.toList());
        List<Account> lockedAccounts = userIds.stream()
                .map(this::loadAccountForUpdate)
                .sorted(Comparator.comparing(Account::getId))
                .collect(Collectors.toList());

        Account from = findLocked(lockedAccounts, fromUserId);
        Account to = findLocked(lockedAccounts, toUserId);
        if (from.getBalance().compareTo(amount) < 0) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Insufficient funds");
        }

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));
        accountRepository.save(from);
        accountRepository.save(to);
        log.info("Transfer {} from user {} to user {}", amount, fromUserId, toUserId);
        return new TransferResponse(fromUserId, toUserId, amount, from.getBalance(), to.getBalance());
    }

    private Account loadAccountForUpdate(Long userId) {
        return accountRepository.findByUserIdForUpdate(userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Account not found for user " + userId));
    }

    private Account findLocked(List<Account> accounts, Long userId) {
        return accounts.stream()
                .filter(account -> account.getUser().getId().equals(userId))
                .findFirst()
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Account not found"));
    }

    private BigDecimal normalize(BigDecimal value) {
        if (value.scale() > 2) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Money value must have no more than 2 fraction digits");
        }
        return value.setScale(2, RoundingMode.UNNECESSARY);
    }
}
