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
public class DashBoardController {

	@Autowired
	private UserService userService;
    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName(); // Logged-in user's email
      User user=  userService.getUserByEmail(email);
    String name=  user.getFullName();
        model.addAttribute("fullName", name);
        return "user_dashboard";
    }
}
