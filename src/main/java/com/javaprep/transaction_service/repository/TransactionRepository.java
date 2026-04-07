package com.javaprep.transaction_service.repository;

import com.javaprep.transaction_service.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByType(String type);

    List<Transaction> findByAmountGreaterThanEqual(double amount);
}