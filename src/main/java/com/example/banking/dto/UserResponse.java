package com.example.banking.dto;

import com.example.banking.entity.EmailData;
import com.example.banking.entity.PhoneData;
import com.example.banking.entity.User;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class UserResponse {

    private final Long id;
    private final String name;
    private final LocalDate dateOfBirth;
    private final BigDecimal balance;
    private final List<String> emails;
    private final List<String> phones;

    public UserResponse(Long id, String name, LocalDate dateOfBirth, BigDecimal balance,
                        List<String> emails, List<String> phones) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.balance = balance;
        this.emails = emails;
        this.phones = phones;
    }

    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getDateOfBirth(),
                user.getAccount().getBalance(),
                user.getEmails().stream().map(EmailData::getEmail).sorted().collect(Collectors.toList()),
                user.getPhones().stream().map(PhoneData::getPhone).sorted().collect(Collectors.toList())
        );
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public List<String> getEmails() {
        return emails;
    }

    public List<String> getPhones() {
        return phones;
    }
}
