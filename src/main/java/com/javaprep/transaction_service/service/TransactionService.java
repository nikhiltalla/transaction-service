package com.javaprep.transaction_service.service;

import com.javaprep.transaction_service.entity.Transaction;
import com.javaprep.transaction_service.exception.InvalidTransactionException;
import com.javaprep.transaction_service.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public Transaction createTransaction(Transaction transaction) {
        validateTransaction(transaction);

        transaction.setType(transaction.getType().toUpperCase());
        transaction.setRiskLevel(calculateRiskLevel(transaction.getAmount()));
        transaction.setCreatedAt(LocalDateTime.now());

        return repository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }

    public List<Transaction> getTransactionsByType(String type) {
        return repository.findByType(type.toUpperCase());
    }

    public List<Transaction> getTransactionsByMinAmount(double minAmount) {
        return repository.findByAmountGreaterThanEqual(minAmount);
    }

    private void validateTransaction(Transaction transaction) {
        if (transaction.getAmount() <= 0) {
            throw new InvalidTransactionException("Amount must be greater than 0");
        }

        if (transaction.getType() == null || transaction.getType().isBlank()) {
            throw new InvalidTransactionException("Type is required");
        }

        String type = transaction.getType().toUpperCase();
        if (!type.equals("CREDIT") && !type.equals("DEBIT")) {
            throw new InvalidTransactionException("Type must be either CREDIT or DEBIT");
        }

        if (transaction.getDescription() == null || transaction.getDescription().isBlank()) {
            throw new InvalidTransactionException("Description is required");
        }
    }

    private String calculateRiskLevel(double amount) {
        if (amount > 10000) {
            return "HIGH";
        }
        if (amount >= 5000) {
            return "MEDIUM";
        }
        return "LOW";
    }
}