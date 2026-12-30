package com.example.FinanTrack.repository;

import com.example.FinanTrack.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

    List<Transaction> findByType(String type);

    List<Transaction> findByCategory(String category);

    List<Transaction> findByTypeAndCategory(
            String type,
            String category
    );

    List<Transaction> findByDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );

    List<Transaction> findByTypeAndDateBetween(
            String type,
            LocalDate startDate,
            LocalDate endDate
    );
}
