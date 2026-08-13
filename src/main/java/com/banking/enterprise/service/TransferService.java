package com.banking.enterprise.service;

import com.banking.enterprise.dto.TransferRequest;
import com.banking.enterprise.dto.TransferResponse;
import com.banking.enterprise.entity.Account;
import com.banking.enterprise.entity.Transaction;
import com.banking.enterprise.exception.AccountNotFoundException;
import com.banking.enterprise.exception.InsufficientBalanceException;
import com.banking.enterprise.repository.AccountRepository;
import com.banking.enterprise.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Transactional
    @CacheEvict(value = "transactions", allEntries = true)
    public TransferResponse transferFunds(TransferRequest request) {
        if (request.getSourceAccountNumber().equals(request.getTargetAccountNumber())) {
            throw new IllegalArgumentException("Source and target accounts must be different.");
        }

        Account sourceAccount = accountRepository.findByAccountNumberWithLock(request.getSourceAccountNumber())
                .orElseThrow(() -> new AccountNotFoundException("Source account not found: " + request.getSourceAccountNumber()));

        Account targetAccount = accountRepository.findByAccountNumberWithLock(request.getTargetAccountNumber())
                .orElseThrow(() -> new AccountNotFoundException("Target account not found: " + request.getTargetAccountNumber()));

        if (sourceAccount.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient balance in account: " + request.getSourceAccountNumber());
        }

        sourceAccount.setBalance(sourceAccount.getBalance().subtract(request.getAmount()));
        targetAccount.setBalance(targetAccount.getBalance().add(request.getAmount()));

        accountRepository.save(sourceAccount);
        accountRepository.save(targetAccount);

        String referenceId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Transaction transaction = Transaction.builder()
                .referenceId(referenceId)
                .sourceAccountNumber(request.getSourceAccountNumber())
                .targetAccountNumber(request.getTargetAccountNumber())
                .amount(request.getAmount())
                .transactionType("TRANSFER")
                .timestamp(LocalDateTime.now())
                .status("SUCCESS")
                .build();

        transactionRepository.save(transaction);

        return TransferResponse.builder()
                .referenceId(referenceId)
                .sourceAccountNumber(request.getSourceAccountNumber())
                .targetAccountNumber(request.getTargetAccountNumber())
                .amount(request.getAmount())
                .status("SUCCESS")
                .timestamp(transaction.getTimestamp())
                .build();
    }
}
