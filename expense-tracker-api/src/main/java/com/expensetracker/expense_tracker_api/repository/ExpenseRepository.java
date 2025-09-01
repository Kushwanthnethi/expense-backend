package com.expensetracker.expense_tracker_api.repository;

import com.expensetracker.expense_tracker_api.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // Fetch all expenses belonging to a specific user by userId
    List<Expense> findByUserId(Long userId);

    // Delete an expense belonging to a user (ensures ownership check)
    long deleteByIdAndUserId(Long expenseId, Long userId);
}

