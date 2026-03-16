package com.tss.accountapp.controller;

import com.tss.accountapp.dto.page.AccountPageDto;
import com.tss.accountapp.dto.request.AccountRequestDto;
import com.tss.accountapp.dto.response.AccountResponseDto;
import com.tss.accountapp.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/accountapp")
public class AccountController {

    private final AccountService accountService;
    private static final Logger logger = LoggerFactory.getLogger(AccountController.class);

    @PostMapping("/account")
    public ResponseEntity<AccountResponseDto> createAccount(@Valid @RequestBody AccountRequestDto dto) {
        logger.info("POST /accountapp/account called for accountHolder: {}", dto.getAccountHolderName());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(accountService.createAccount(dto));
    }

    @GetMapping("/account")
    public ResponseEntity<AccountPageDto> getAllAccounts(
            @RequestParam(required = false) Integer pageNo,
            @RequestParam(required = false) Integer pageSize
    ) {
        logger.info("GET /accountapp/account called");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(accountService.getAllAccounts(pageNo, pageSize));
    }

    @GetMapping("/account/{accountNumber}")
    public ResponseEntity<AccountResponseDto> getAccountByNumber(
            @PathVariable int accountNumber
    ) {
        logger.info("GET /accountapp/account/{} called", accountNumber);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(accountService.getAccountByNumber(accountNumber));
    }

    @DeleteMapping("/account/{accountNumber}")
    public ResponseEntity<Void> deleteAccount(
            @PathVariable int accountNumber
    ) {
        logger.info("DELETE /accountapp/account/{} called", accountNumber);
        accountService.deleteAccountByNumber(accountNumber);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/account/{accountNumber}/update")
    public ResponseEntity<AccountResponseDto> updateProfile(
            @PathVariable int accountNumber,
            @RequestBody Map<String, String> request
    ) {
        logger.info("PATCH /accountapp/account/{}/update called", accountNumber);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        accountService.updateContact(
                                accountNumber,
                                request.get("accountHolderEmail"),
                                request.get("accountHolderContact")
                        )
                );
    }

    @PatchMapping("/account/{accountNumber}/debit")
    public ResponseEntity<Void> debit(
            @PathVariable int accountNumber,
            @RequestBody Map<String, Double> requestBody
    ) {
        logger.info("PATCH /accountapp/account/{}/debit called with amount={}", accountNumber, requestBody.get("amount"));
        accountService.debit(accountNumber, requestBody.get("amount"));
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PatchMapping("/account/{accountNumber}/credit")
    public ResponseEntity<Void> credit(
            @PathVariable int accountNumber,
            @RequestBody Map<String, Double> requestBody
    ){
        logger.info("PATCH /accountapp/account/{}/credit called with amount={}", accountNumber, requestBody.get("amount"));
        accountService.credit(accountNumber, requestBody.get("amount"));
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}