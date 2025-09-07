package com.bankingapp.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bankingapp.model.Tranascation;

import com.bankingapp.service.TranascationService;
import com.bankingapp.service.UserService;

@Controller
public class ViewController {

	@Autowired
	private TranascationService tranascationService;
	@Autowired
	public UserService userService;

	@GetMapping("/transactions")
	public String viewTransactions(@RequestParam(name = "page", defaultValue = "0") int page, Model model,
			Principal principal) {
		String email = principal.getName(); // login user ka
		String accountNumber = userService.getAccountNumberByEmail(email);

		// List<Tranascation> tranascation
		// =tranascationService.getTransactionsForAccount(accountNumber);

		// model.addAttribute("transactions", tranascation);
		// model.addAttribute(accountNumber,accountNumber);
		Page<Tranascation> transactions = tranascationService.getTransactionsForAccount(accountNumber, page, 5); // 5
																													// per
																													// page

		model.addAttribute("transactions", transactions.getContent());
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", transactions.getTotalPages());

		return "view_tranascation";
	}

	/*
	 * @GetMapping("/transactions") public String
	 * viewTransactions(@RequestParam(name ="page",defaultValue = "0") int page,
	 * Model model, Principal principal) { String loggedInAccount
	 * =userService.getAccountNumberByEmail(principal.getName()); Page<Tranascation>
	 * transactions = tranascationService.getTransactionsForAccount(loggedInAccount,
	 * page, 5); // 5 per page
	 * 
	 * model.addAttribute("transactions", transactions.getContent());
	 * model.addAttribute("currentPage", page); model.addAttribute("totalPages",
	 * transactions.getTotalPages());
	 * 
	 * return "sample_view";
	 */

}
