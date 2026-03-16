package com.tss.accountapp.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountResponseDto {

    private int accountId;
    private int accountNumber;
    private String name;
    private double balance;
    private String email;
    private String mobileNumber;
    private LocalDate accountCreationDate;
}
