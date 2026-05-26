package com.example.banking.dto;

import java.math.BigDecimal;

public class TransferResponse {

    private final Long fromUserId;
    private final Long toUserId;
    private final BigDecimal value;
    private final BigDecimal fromBalance;
    private final BigDecimal toBalance;

    public TransferResponse(Long fromUserId, Long toUserId, BigDecimal value,
                            BigDecimal fromBalance, BigDecimal toBalance) {
        this.fromUserId = fromUserId;
        this.toUserId = toUserId;
        this.value = value;
        this.fromBalance = fromBalance;
        this.toBalance = toBalance;
    }

    public Long getFromUserId() {
        return fromUserId;
    }

    public Long getToUserId() {
        return toUserId;
    }

    public BigDecimal getValue() {
        return value;
    }

    public BigDecimal getFromBalance() {
        return fromBalance;
    }

    public BigDecimal getToBalance() {
        return toBalance;
    }
}
