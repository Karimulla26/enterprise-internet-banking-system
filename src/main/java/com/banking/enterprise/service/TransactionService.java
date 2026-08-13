package com.banking.enterprise.service;

import com.banking.enterprise.dto.TransactionDto;
import com.banking.enterprise.entity.Transaction;
import com.banking.enterprise.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

    @Cacheable(value = "transactions", key = "#accountNumber")
    public List<TransactionDto> getTransactionHistory(String accountNumber) {
        List<Transaction> transactions = transactionRepository
                .findBySourceAccountNumberOrTargetAccountNumberOrderByTimestampDesc(accountNumber, accountNumber);

        return transactions.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private TransactionDto mapToDto(Transaction transaction) {
        return TransactionDto.builder()
                .id(transaction.getId())
                .referenceId(transaction.getReferenceId())
                .sourceAccountNumber(transaction.getSourceAccountNumber())
                .targetAccountNumber(transaction.getTargetAccountNumber())
                .amount(transaction.getAmount())
                .transactionType(transaction.getTransactionType())
                .timestamp(transaction.getTimestamp())
                .status(transaction.getStatus())
                .build();
    }
}
