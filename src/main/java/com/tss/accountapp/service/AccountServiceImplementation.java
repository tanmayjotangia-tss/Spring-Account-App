package com.tss.accountapp.service;

import com.tss.accountapp.dto.page.AccountPageDto;
import com.tss.accountapp.dto.request.AccountRequestDto;
import com.tss.accountapp.dto.response.AccountResponseDto;
import com.tss.accountapp.entity.Account;
import com.tss.accountapp.exception.ResourceNotFoundException;
import com.tss.accountapp.mapper.AccountMapper;
import com.tss.accountapp.repository.AccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountServiceImplementation implements AccountService{
    private final AccountRepository accountRepository;
    private final AccountMapper mapper;
    private static final Logger logger = LoggerFactory.getLogger(AccountServiceImplementation.class);
    private final NotificationProcessor notificationProcessor;
    private int generateAccountNumber(){
        return new Random().nextInt(900000) + 100000;
    }
    private Account getAccount(int accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account",accountNumber));
    }

    @Override
    public AccountResponseDto createAccount(AccountRequestDto dto) {
        Account account  = mapper.toEntity(dto);
        account.setAccountNumber(generateAccountNumber());
        account.setAccountCreationDate(LocalDate.now());
        account.setNotificationType(dto.getNotificationType());
        Account saved = accountRepository.save(account);
        logger.info("Creating account for user: {}", dto.getAccountHolderName());
        return mapper.toDto(saved);
    }

    @Override
    public AccountPageDto getAllAccounts(Integer pageNo, Integer pageSize) {

        // If pagination not provided → return all records
        if(pageNo == null || pageSize == null){

            List<AccountResponseDto> accounts =
                    accountRepository.findAll()
                            .stream()
                            .map(mapper::toDto)
                            .toList();

            return new AccountPageDto(
                    accounts,
                    accounts.size(),
                    accounts.size(),
                    1,
                    true
            );
        }

        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<Account> page = accountRepository.findAll(pageable);

        List<AccountResponseDto> accounts =
                page.getContent()
                        .stream()
                        .map(mapper::toDto)
                        .toList();

        return new AccountPageDto(
                accounts,
                page.getNumberOfElements(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isLast()
        );
    }

    @Override
    public AccountResponseDto getAccountByNumber(int accountNumber) {
        logger.info("Fetching account with number: " + accountNumber);
        return mapper.toDto(getAccount(accountNumber));
    }

    @Override
    public void deleteAccountByNumber(int accountNumber) {
        logger.info("Deleting account number: " + accountNumber);
        accountRepository.delete(getAccount(accountNumber));
    }

    @Override
    @Transactional
    public AccountResponseDto updateContact(int accountNumber, String email, String mobile) {
        Account account = getAccount(accountNumber);
        if(email != null)
            account.setAccountHolderEmail(email);

        if(mobile != null)
            account.setAccountHolderContact(mobile);
        logger.info("Updating account with account number: " + accountNumber);
        return mapper.toDto(account);
    }

    @Override
    @Transactional
    public void debit(int accountNumber, double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        Account account = getAccount(accountNumber);

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        logger.info("Debiting {} from account {}", amount, accountNumber);

        account.setBalance(account.getBalance() - amount);

        String message = "Amount debited: " + amount +
                ". Remaining balance: " + account.getBalance();

        notificationProcessor.send(
                account.getNotificationType(),
                message,
                account.getNotificationType().equals("email") ?
                        account.getAccountHolderEmail() :
                        account.getAccountHolderContact()
        );
    }
    @Override
    @Transactional
    public void credit(int accountNumber, double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        Account account = getAccount(accountNumber);

        logger.info("Crediting {} to account {}", amount, accountNumber);

        account.setBalance(account.getBalance() + amount);

        String message = "Amount credited: " + amount +
                ". New balance: " + account.getBalance();

        notificationProcessor.send(
                account.getNotificationType(),
                message,
                account.getNotificationType().equals("email") ?
                        account.getAccountHolderEmail() :
                        account.getAccountHolderContact()
        );
    }
}
