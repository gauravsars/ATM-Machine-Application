package com.example.atm.repository;

import com.example.atm.entity.AtmTransaction;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<AtmTransaction, Long> {

    List<AtmTransaction> findByAccountAccountNumberOrderByCreatedAtDesc(String accountNumber);
}
