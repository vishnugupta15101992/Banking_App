package com.bankingapp.service;

import com.bankingapp.model.LoanEnquiry;
import com.bankingapp.repository.LoanEnquiryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanEnquiryService {

    private final LoanEnquiryRepository loanEnquiryRepository;

    public LoanEnquiryService(LoanEnquiryRepository loanEnquiryRepository) {
        this.loanEnquiryRepository = loanEnquiryRepository;
    }

    public LoanEnquiry saveEnquiry(LoanEnquiry enquiry) {
        enquiry.setStatus("Pending");
        return loanEnquiryRepository.save(enquiry);
    }

    public List<LoanEnquiry> getUserEnquiries(String accountNumber) {
        return loanEnquiryRepository.findByAccountNumber(accountNumber);
    }
}
