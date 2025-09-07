package com.bankingapp.repository;

import com.bankingapp.model.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email); // for login
    Optional<User> findByAccountNumber(String accountNumber);

}
