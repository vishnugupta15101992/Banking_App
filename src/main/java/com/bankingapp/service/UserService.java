package com.bankingapp.service;

import com.bankingapp.helper.AccountNumberGenerator;
import com.bankingapp.model.Tranascation;
import com.bankingapp.model.User;
import com.bankingapp.repository.TranascationRepository;
import com.bankingapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
	@Autowired
	private TranascationRepository tranascationRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;

	public User registerUser(User user) {
		User existingUser = userRepository.findByEmail(user.getEmail());
		if (existingUser != null) {
			throw new RuntimeException("Email already registered");

		}
		String accountNumber = AccountNumberGenerator.generateAccountNumber(user.getBranchCode());
		user.setAccountNumber(accountNumber);
		user.setBalance(20000.0);
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(user);
	}

	// transfer logic

	public void transferFunds(String fromAccount, String toAccount, double amount) {
		User sender = userRepository.findByAccountNumber(fromAccount)
				.orElseThrow(() -> new RuntimeException("Sender account not found"));

		User receiver = userRepository.findByAccountNumber(toAccount)
				.orElseThrow(() -> new RuntimeException("Receiver account not found"));

		if (sender.getBalance() < amount) {
			throw new RuntimeException("Insufficient balance");
		}

		sender.setBalance(sender.getBalance() - amount);
		receiver.setBalance(receiver.getBalance() + amount);

		userRepository.save(sender);
		userRepository.save(receiver);
	}

	public String getAccountNumberByEmail(String email) {
		User user = userRepository.findByEmail(email);
		return user != null ? user.getAccountNumber() : null;
	}
	public void saveTransaction(Tranascation transaction) {
	    tranascationRepository.save(transaction);
	}

	public User getUserByEmail(String email) {
		return userRepository.findByEmail(email);
	}

	public Optional<User> getUserById(Long id) {
		return userRepository.findById(id);
	}
}
