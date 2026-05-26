package com.example.banking.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

public class PhoneRequest {

    @NotBlank
    @Pattern(regexp = "^7\\d{10,12}$")
    private String phone;

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
