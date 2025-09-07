package com.bankingapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bankingapp.model.LoanEnquiry;
import java.util.List;

public interface LoanEnquiryRepository extends JpaRepository<LoanEnquiry, Long> {
    List<LoanEnquiry> findByAccountNumber(String accountNumber);
}
