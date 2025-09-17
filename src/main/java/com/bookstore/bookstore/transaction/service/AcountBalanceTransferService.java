package com.bookstore.bookstore.transaction.service;

import com.bookstore.bookstore.exception.ResourceNotFoundException;
import com.bookstore.bookstore.model.ServerResponse;
import com.bookstore.bookstore.transaction.entity.Account;
import com.bookstore.bookstore.transaction.entity.FundTransfer;
import com.bookstore.bookstore.transaction.model.AccountTransferRequest;
import com.bookstore.bookstore.transaction.repository.AccountRepository;
import com.bookstore.bookstore.transaction.repository.FundTransferRepository;
import com.bookstore.bookstore.util.ResponseUtility;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AcountBalanceTransferService {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private FundTransferRepository fundTransferRepository;

    @Transactional()
    public ServerResponse transferBalance(AccountTransferRequest request) {
        if (request == null || request.getFromAccountNumber() == null || request.getToAccountNumber() == null || request.getBalance() <= 0) {
            throw new IllegalArgumentException("Invalid transfer request");
        }
        FundTransfer fundTransfer = new FundTransfer();
        fundTransfer.setFromAccountNumber(request.getFromAccountNumber());
        fundTransfer.setToAccountNumber(request.getToAccountNumber());
        fundTransfer.setAmount(request.getBalance());
        //for success condition
        debitAccount(request);
//        for rollback condition
//        String debitMessage = debitAccount(request);
//        if (debitMessage != null) {
//            System.out.println(debitMessage);
//            // If debitAccount returns something (indicating an issue), throw exception
//            throw new DataIntegrityViolationException("Duplicate email or null field detected");
//        }
        creditAccount(request);

        fundTransferRepository.save(fundTransfer);
        return ResponseUtility.getSuccessfulServerResponse("Account Balance Transfer Successfully");
    }

    private String debitAccount(AccountTransferRequest request) {
        Optional<Account> optionalAccount = accountRepository.findByAccountNumber(request.getToAccountNumber());
        Double balance = optionalAccount.get().getBalance();
        Double AddedBalance = request.getBalance();
        balance = balance + AddedBalance;
        if (optionalAccount.isPresent()) {
            Account account = optionalAccount.get();
            account.setBalance(balance);
            accountRepository.save(account);
        } else {
            throw new ResourceNotFoundException(request.getToAccountNumber());
        }
        return "Account Balance Debited Successfully";
    }

    private String creditAccount(AccountTransferRequest request) {
        Optional<Account> optionalAccount = accountRepository.findByAccountNumber(request.getFromAccountNumber());
        Double balance = optionalAccount.get().getBalance();
        Double deductBalance = request.getBalance();
        balance = balance - deductBalance;
        if (optionalAccount.isPresent()) {
            Account account = optionalAccount.get();
            account.setBalance(balance);
            accountRepository.save(account);
        } else {
            throw new ResourceNotFoundException(request.getToAccountNumber());
        }
        return "Account Balance Credited Successfully";
    }
}
