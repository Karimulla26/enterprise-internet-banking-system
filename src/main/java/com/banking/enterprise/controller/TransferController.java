package com.banking.enterprise.controller;

import com.banking.enterprise.dto.TransferRequest;
import com.banking.enterprise.dto.TransferResponse;
import com.banking.enterprise.service.TransferService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/transfers")
@RequiredArgsConstructor
@Tag(name = "Fund Transfers", description = "Endpoints for executing transactional fund transfers between accounts")
public class TransferController {

    private final TransferService transferService;

    @PostMapping
    @Operation(summary = "Transfer funds", description = "Executes fund transfer with balance verification and pessimistic transaction lock")
    public ResponseEntity<TransferResponse> transferFunds(@Valid @RequestBody TransferRequest request) {
        return ResponseEntity.ok(transferService.transferFunds(request));
    }
}
