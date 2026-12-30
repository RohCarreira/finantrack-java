package com.example.FinanTrack.controller;

import com.example.FinanTrack.entity.Transaction;
import com.example.FinanTrack.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public Transaction create(@RequestBody Transaction transaction) {
        return service.create(transaction);
    }

    @GetMapping
    public List<Transaction> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Transaction findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Transaction update(
            @PathVariable Long id,
            @RequestBody Transaction transaction) {
        return service.update(id, transaction);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/period")
    public List<Transaction> findByPeriod(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {
        return service.findByPeriod(start, end);
    }

    @GetMapping("/category/{category}")
    public List<Transaction> findByCategory(
            @PathVariable String category) {
        return service.findByCategory(category);
    }
}
