package com.bankingapp.controller;

import com.bankingapp.model.LoanEnquiry;
import com.bankingapp.service.LoanEnquiryService;
import com.bankingapp.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
public class LoanEnquiryController {

    private final LoanEnquiryService loanEnquiryService;
    private final UserService userService;

    public LoanEnquiryController(LoanEnquiryService loanEnquiryService, UserService userService) {
        this.loanEnquiryService = loanEnquiryService;
        this.userService = userService;
    }

    @GetMapping("/loan")
    public String showEnquiryForm(Model model) {
        model.addAttribute("loanEnquiry", new LoanEnquiry());
        return "loan_enquiry_form";
    }

    @PostMapping("/loan")
    public String submitEnquiry(@ModelAttribute LoanEnquiry loanEnquiry, Principal principal) {
        String accountNumber = userService.getAccountNumberByEmail(principal.getName());
        loanEnquiry.setAccountNumber(accountNumber);
        loanEnquiryService.saveEnquiry(loanEnquiry);
        return "redirect:/my-enquiries";
    }

    @GetMapping("/my-enquiries")
    public String viewMyEnquiries(Model model, Principal principal) {
        String accountNumber = userService.getAccountNumberByEmail(principal.getName());
        model.addAttribute("enquiries", loanEnquiryService.getUserEnquiries(accountNumber));
        return "loan_enquiry_list";
    }
}
