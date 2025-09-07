package com.bankingapp.service;

import com.bankingapp.model.Tranascation;
import com.bankingapp.model.TranascationType;
import com.bankingapp.repository.TranascationRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TranascationService {

    private final  TranascationRepository  tranascationRepository;

    public  TranascationService( TranascationRepository  tranascationRepository) {
        this. tranascationRepository =  tranascationRepository;
    }

    // Main function to handle fund transfer
    public void recordTransaction(String fromAccount, String toAccount, double amount) {
        // Debit from sender's account
    	 Tranascation debitTransaction = new  Tranascation();
        debitTransaction.setFromAccount(fromAccount);
        debitTransaction.setToAccount(toAccount);
        debitTransaction.setAmount(amount);
        debitTransaction.setDate(LocalDateTime.now());
        debitTransaction.setType( TranascationType.DEBIT);
        tranascationRepository.save(debitTransaction);

        // Credit to receiver's account
        Tranascation creditTransaction = new  Tranascation();
        creditTransaction.setFromAccount(toAccount);
        creditTransaction.setToAccount(fromAccount);
        creditTransaction.setAmount(amount);
        creditTransaction.setDate(LocalDateTime.now());
        creditTransaction.setType( TranascationType.CREDIT);
        tranascationRepository.save(creditTransaction);
    }

    public List< Tranascation> getTransactionsForAccount(String accountNumber) {
        return  tranascationRepository.findByFromAccountOrToAccountOrderByDateDesc(accountNumber, accountNumber);
    }
    public Page<Tranascation> getTransactionsForAccount(String accountNumber, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("date").descending());
        return tranascationRepository.findByFromAccountOrToAccount(accountNumber, accountNumber, pageable);
    }

}
