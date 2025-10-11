package com.project.personalexpensetracker.Services;

import com.project.personalexpensetracker.Models.Transactions;
import com.project.personalexpensetracker.Repository.TransactionRepository;
import jakarta.transaction.Transactional;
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

        return transactionRepo.save(transaction);
    }

    @Transactional
    public Transactions DeleteTransactionByUsernameAndId(String username, Long id) {
        return transactionRepo.deleteTransactionsByUser_UsernameAndId(username, id);
    }

    public Transactions GetTransactionByUsernameAndId(String username, Long id) {
        return transactionRepo.findByUser_UsernameAndId(username, id);
    }
}
