package com.banking.enterprise.service;

import com.banking.enterprise.dto.TransferRequest;
import com.banking.enterprise.dto.TransferResponse;
import com.banking.enterprise.entity.Account;
import com.banking.enterprise.entity.Transaction;
import com.banking.enterprise.exception.InsufficientBalanceException;
import com.banking.enterprise.repository.AccountRepository;
import com.banking.enterprise.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransferServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private TransferService transferService;

    private Account sourceAccount;
    private Account targetAccount;

    @BeforeEach
    void setUp() {
        sourceAccount = Account.builder()
                .id(1L)
                .accountNumber("ACC100")
                .balance(new BigDecimal("1000.00"))
                .accountType("SAVINGS")
                .build();

        targetAccount = Account.builder()
                .id(2L)
                .accountNumber("ACC200")
                .balance(new BigDecimal("500.00"))
                .accountType("SAVINGS")
                .build();
    }

    @Test
    void transferFunds_Success() {
        TransferRequest request = new TransferRequest("ACC100", "ACC200", new BigDecimal("200.00"));

        when(accountRepository.findByAccountNumberWithLock("ACC100")).thenReturn(Optional.of(sourceAccount));
        when(accountRepository.findByAccountNumberWithLock("ACC200")).thenReturn(Optional.of(targetAccount));
        when(transactionRepository.save(any(Transaction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TransferResponse response = transferService.transferFunds(request);

        assertNotNull(response);
        assertEquals("SUCCESS", response.getStatus());
        assertEquals(new BigDecimal("800.00"), sourceAccount.getBalance());
        assertEquals(new BigDecimal("700.00"), targetAccount.getBalance());

        verify(accountRepository, times(1)).save(sourceAccount);
        verify(accountRepository, times(1)).save(targetAccount);
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }

    @Test
    void transferFunds_InsufficientBalance_ThrowsException() {
        TransferRequest request = new TransferRequest("ACC100", "ACC200", new BigDecimal("2000.00"));

        when(accountRepository.findByAccountNumberWithLock("ACC100")).thenReturn(Optional.of(sourceAccount));
        when(accountRepository.findByAccountNumberWithLock("ACC200")).thenReturn(Optional.of(targetAccount));

        assertThrows(InsufficientBalanceException.class, () -> transferService.transferFunds(request));
    }
}
