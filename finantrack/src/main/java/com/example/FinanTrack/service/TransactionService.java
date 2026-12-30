package com.example.FinanTrack.service;

import com.example.FinanTrack.entity.Transaction;
import com.example.FinanTrack.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public Transaction create(Transaction transaction) {
        return repository.save(transaction);
    }

    public List<Transaction> findAll() {
        return repository.findAll();
    }

    public Transaction findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Transação não encontrada"));
    }

    public Transaction update(Long id, Transaction updated) {
        Transaction transaction = findById(id);

        transaction.setDescription(updated.getDescription());
        transaction.setAmount(updated.getAmount());
        transaction.setType(updated.getType());
        transaction.setDate(updated.getDate());
        transaction.setCategory(updated.getCategory());

        return repository.save(transaction);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Transaction> findByPeriod(
            LocalDate start,
            LocalDate end
    ) {
        return repository.findByDateBetween(start, end);
    }

    public List<Transaction> findByCategory(String category) {
        return repository.findByCategory(category);
    }
}
