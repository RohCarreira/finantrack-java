package com.example.FinanTrack.service;

import com.example.FinanTrack.entity.Transaction;
import com.example.FinanTrack.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final TransactionRepository repository;

    public DashboardService(TransactionRepository repository) {
        this.repository = repository;
    }

    public Map<String, BigDecimal> getSummary() {

        List<Transaction> transactions = repository.findAll();

        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expenses = BigDecimal.ZERO;

        for (Transaction transaction : transactions) {

            if ("INCOME".equalsIgnoreCase(transaction.getType())) {
                income = income.add(transaction.getAmount());
            }

            if ("EXPENSE".equalsIgnoreCase(transaction.getType())) {
                expenses = expenses.add(transaction.getAmount());
            }
        }

        BigDecimal balance = income.subtract(expenses);

        Map<String, BigDecimal> summary = new HashMap<>();

        summary.put("totalIncome", income);
        summary.put("totalExpenses", expenses);
        summary.put("balance", balance);

        return summary;
    }
}
