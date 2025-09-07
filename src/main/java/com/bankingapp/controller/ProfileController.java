package com.bankingapp.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bankingapp.model.User;
import com.bankingapp.service.UserService;

@Controller
public class ProfileController {
	@Autowired
	private  UserService userService;
	@GetMapping("/profile")
	public String viewProfile(Model model, Principal principal) {
	    User user = userService.getUserByEmail(principal.getName()); // लॉगिन user fetch
	    model.addAttribute("user", user);
	    return "profile";
	}

}
