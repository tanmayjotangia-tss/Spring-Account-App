package com.tss.accountapp.service;

import com.tss.accountapp.dto.page.AccountPageDto;
import com.tss.accountapp.dto.request.AccountRequestDto;
import com.tss.accountapp.dto.response.AccountResponseDto;

public interface AccountService {

    AccountResponseDto createAccount(AccountRequestDto dto);

    AccountPageDto getAllAccounts(Integer pageNo, Integer pageSize);

    AccountResponseDto getAccountByNumber(int accountNumber);

    void deleteAccountByNumber(int accountNumber);

    AccountResponseDto updateContact(int accountNumber, String email, String mobile);

    void debit(int accountNumber, double amount);

    void credit(int accountNumber, double amount);
}
