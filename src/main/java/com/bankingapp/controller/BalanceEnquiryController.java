package com.bankingapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bankingapp.model.User;
import com.bankingapp.service.UserService;

@Controller
public class BalanceEnquiryController {

    @Autowired
    private UserService userService;

    @GetMapping("/balance")
    public String showBalance(Model model) {
        // Logged-in user ka email lete hain
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        // DB se user ka data lete hain
        User user = userService.getUserByEmail(email);

        // Model me data bhejte hain
        model.addAttribute("accountNumber", user.getAccountNumber());
        model.addAttribute("balance", user.getBalance());

        return "balance_enquiry";
    }
}
