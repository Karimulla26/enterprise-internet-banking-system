package com.banking.enterprise.controller;

import com.banking.enterprise.dto.TransactionDto;
import com.banking.enterprise.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
@Tag(name = "Transaction History", description = "Endpoints for retrieving transaction history with Redis caching")
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping("/history/{accountNumber}")
    @Operation(summary = "Get transaction history", description = "Retrieves transaction history for an account number (cached via Redis)")
    public ResponseEntity<List<TransactionDto>> getTransactionHistory(@PathVariable String accountNumber) {
        return ResponseEntity.ok(transactionService.getTransactionHistory(accountNumber));
    }
}
