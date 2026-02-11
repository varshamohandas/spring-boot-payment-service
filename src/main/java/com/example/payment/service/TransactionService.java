package com.example.payment.service;

import com.example.payment.model.Transaction;
import com.example.payment.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transRepo;

    public Transaction createTransaction(Transaction trans){
        trans.setStatus("SUCCESS");
        return transRepo.save(trans);
    }

    public List<Transaction> getAllTransactions(){
        return transRepo.findAll();
    }
}
