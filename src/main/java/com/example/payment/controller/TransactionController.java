package com.example.payment.controller;

import com.example.payment.model.Transaction;
import com.example.payment.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transService;

    @PostMapping
    public Transaction create(@RequestBody Transaction trans) {
        return transService.createTransaction(trans);
    }

    @GetMapping
    public List<Transaction> getAll() {
        return transService.getAllTransactions();
    }
}
