package com.project.personalexpensetracker.Repository;

import com.project.personalexpensetracker.Models.Transactions;
import com.project.personalexpensetracker.Models.Users;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transactions,Long> {

    List<Transactions> getTransactionsByUser_Username(String username);

    @Transactional
    Transactions deleteTransactionsByUser_UsernameAndId(String userUsername, Long id);

    Transactions findByUser_UsernameAndId(String userUsername, Long id);
}
