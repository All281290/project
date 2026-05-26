package com.example.banking.service;

import com.example.banking.entity.Account;
import com.example.banking.repository.AccountRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BalanceAccrualService {

    private static final Logger log = LoggerFactory.getLogger(BalanceAccrualService.class);

    private final AccountRepository accountRepository;
    private final BigDecimal accrualRate;
    private final BigDecimal maxMultiplier;

    public BalanceAccrualService(AccountRepository accountRepository,
                                 @Value("${app.balance.accrual-rate}") BigDecimal accrualRate,
                                 @Value("${app.balance.max-multiplier}") BigDecimal maxMultiplier) {
        this.accountRepository = accountRepository;
        this.accrualRate = accrualRate;
        this.maxMultiplier = maxMultiplier;
    }

    @Scheduled(fixedRate = 30000)
    @Transactional
    public void accrue() {
        List<Account> accounts = accountRepository.findAllForUpdate();
        int changed = 0;
        for (Account account : accounts) {
            BigDecimal maxBalance = money(account.getInitialBalance().multiply(maxMultiplier));
            if (account.getBalance().compareTo(maxBalance) >= 0) {
                continue;
            }
            BigDecimal increased = money(account.getBalance().multiply(BigDecimal.ONE.add(accrualRate)));
            account.setBalance(increased.min(maxBalance));
            changed++;
        }
        if (changed > 0) {
            log.info("Accrued balances for {} accounts", changed);
        }
    }

    private BigDecimal money(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP);
    }
}
