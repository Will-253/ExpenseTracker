package com.project.personalexpensetracker.Services;

import com.project.personalexpensetracker.Models.Transactions;
import com.project.personalexpensetracker.Repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepo;

    public TransactionService(TransactionRepository transactionRepo) {
        this.transactionRepo = transactionRepo;
    }

    public List<Transactions> GetTransactionsByUser(String username) {
       return transactionRepo.getTransactionsByUser_Username(username);
    }

    public Transactions CreateNewTransaction(Transactions transaction) {

        transactionRepo.save(transaction);
        return transaction;
    }
}
