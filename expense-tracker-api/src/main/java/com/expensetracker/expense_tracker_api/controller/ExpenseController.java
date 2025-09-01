package com.expensetracker.expense_tracker_api.controller;

import com.expensetracker.expense_tracker_api.dto.ExpenseRequest;
import com.expensetracker.expense_tracker_api.model.Expense;
import com.expensetracker.expense_tracker_api.model.User;
import com.expensetracker.expense_tracker_api.repository.ExpenseRepository;
import com.expensetracker.expense_tracker_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/expenses") // ✅ Match frontend calls
public class ExpenseController {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ Create expense for a given user
    @PostMapping
    public Expense addExpense(@PathVariable Long userId, @RequestBody ExpenseRequest expenseRequest) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // If no date sent, default to today
        LocalDate expenseDate = (expenseRequest.getDate() != null)
                ? expenseRequest.getDate()
                : LocalDate.now();

        Expense expense = new Expense(
                expenseRequest.getDescription(),
                expenseRequest.getAmount(),
                expenseRequest.getCategory(),
                expenseDate,
                user
        );

        return expenseRepository.save(expense);
    }

    // ✅ Fetch all expenses for a specific user
    @GetMapping
    public List<Expense> getExpensesByUser(@PathVariable Long userId) {
        return expenseRepository.findByUserId(userId);
    }

    // ✅ Delete a specific expense by ID for a user
    @DeleteMapping("/{expenseId}")
    public String deleteExpense(@PathVariable Long userId, @PathVariable Long expenseId) {
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        if (!expense.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized delete attempt");
        }

        expenseRepository.delete(expense);
        return "Expense deleted successfully";
    }
}
