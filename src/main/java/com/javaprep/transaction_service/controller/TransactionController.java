package com.javaprep.transaction_service.controller;

import com.javaprep.transaction_service.entity.Transaction;
import com.javaprep.transaction_service.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public Transaction create(@RequestBody Transaction transaction) {
        return service.createTransaction(transaction);
    }

    @GetMapping
    public List<Transaction> getTransactions(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) Double minAmount) {

        if (type != null) {
            return service.getTransactionsByType(type);
        }

        if (minAmount != null) {
            return service.getTransactionsByMinAmount(minAmount);
        }

        return service.getAllTransactions();
    }
}