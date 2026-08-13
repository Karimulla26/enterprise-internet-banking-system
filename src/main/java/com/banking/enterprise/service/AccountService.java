package com.banking.enterprise.service;

import com.banking.enterprise.dto.AccountDto;
import com.banking.enterprise.entity.Account;
import com.banking.enterprise.entity.User;
import com.banking.enterprise.exception.AccountNotFoundException;
import com.banking.enterprise.repository.AccountRepository;
import com.banking.enterprise.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    @Transactional
    public AccountDto createAccount(String username, String accountType, BigDecimal initialDeposit) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + username));

        String accountNumber = "ACC" + System.currentTimeMillis();

        Account account = Account.builder()
                .accountNumber(accountNumber)
                .accountType(accountType != null ? accountType : "SAVINGS")
                .balance(initialDeposit != null ? initialDeposit : BigDecimal.ZERO)
                .user(user)
                .build();

        Account saved = accountRepository.save(account);
        return mapToDto(saved);
    }

    public AccountDto getAccountByNumber(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));
        return mapToDto(account);
    }

    public List<AccountDto> getUserAccounts(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + username));

        return accountRepository.findByUserId(user.getId())
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private AccountDto mapToDto(Account account) {
        return AccountDto.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .accountType(account.getAccountType())
                .username(account.getUser().getUsername())
                .build();
    }
}
