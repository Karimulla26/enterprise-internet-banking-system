package com.banking.enterprise.controller;

import com.banking.enterprise.dto.AccountDto;
import com.banking.enterprise.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
@Tag(name = "Account Management", description = "Endpoints for creating and retrieving bank accounts")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    @Operation(summary = "Create a new bank account", description = "Creates a SAVINGS or CHECKING account for authenticated user")
    public ResponseEntity<AccountDto> createAccount(
            Authentication authentication,
            @RequestParam(defaultValue = "SAVINGS") String accountType,
            @RequestParam(defaultValue = "0.00") BigDecimal initialDeposit) {

        String username = authentication.getName();
        return ResponseEntity.ok(accountService.createAccount(username, accountType, initialDeposit));
    }

    @GetMapping("/me")
    @Operation(summary = "Get user accounts", description = "Retrieves all accounts belonging to the authenticated user")
    public ResponseEntity<List<AccountDto>> getMyAccounts(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(accountService.getUserAccounts(username));
    }

    @GetMapping("/{accountNumber}")
    @Operation(summary = "Get account details", description = "Retrieves details of a specific account by account number")
    public ResponseEntity<AccountDto> getAccount(@PathVariable String accountNumber) {
        return ResponseEntity.ok(accountService.getAccountByNumber(accountNumber));
    }
}
