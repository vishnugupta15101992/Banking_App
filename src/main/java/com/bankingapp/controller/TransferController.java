package com.bankingapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.bankingapp.model.Tranascation;
import com.bankingapp.service.TranascationService;
import com.bankingapp.service.UserService;

@Controller
public class TransferController {

    @Autowired
    public UserService userService;
    @Autowired
	private TranascationService tranascationservice;
    // ✅ Show transfer form
    @GetMapping("/transfer")
    public String showTransferForm(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        String accountNumber = userService.getAccountNumberByEmail(email);

        Tranascation txn = new Tranascation();
        txn.setFromAccount(accountNumber); // Logged-in user ka account set

        model.addAttribute("transferRequest", txn);
        return "transfer";
    }

    // ✅ Process transfer
    @PostMapping("/transfer")
    public String processTransfer(@ModelAttribute Tranascation tranascation, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        String fromAccount = userService.getAccountNumberByEmail(email);

        // Validate — logged-in user apne account se hi transfer kare
        if (!fromAccount.equals(tranascation.getFromAccount())) {
        	 tranascation.setFromAccount(fromAccount);
            model.addAttribute("message", "❌ You can only transfer from your own account!");
           
            model.addAttribute("transferRequest", tranascation);
            return "transfer";
        }

        // Proceed with transfer
        userService.transferFunds(fromAccount, tranascation.getToAccount(), tranascation.getAmount());
        
        tranascationservice.recordTransaction(fromAccount, tranascation.getToAccount(), tranascation.getAmount());
       

        model.addAttribute("transferRequest", new Tranascation());
        model.addAttribute("message", "✅ ₹" + tranascation.getAmount()
                + " transferred successfully to account: " + tranascation.getToAccount());

        return "transfer";
    }
}

