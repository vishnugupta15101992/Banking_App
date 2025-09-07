package com.bankingapp.repository;

import com.bankingapp.model.Tranascation;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TranascationRepository extends JpaRepository<Tranascation, Long> {
    List<Tranascation> findByFromAccountOrToAccountOrderByDateDesc(String fromAccount, String toAccount);
    
    Page<Tranascation> findByFromAccountOrToAccount(String fromAccount, String toAccount, Pageable pageable);

}
