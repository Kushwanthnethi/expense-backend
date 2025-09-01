package com.expensetracker.expense_tracker_api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class ExpenseRequest {

    private String description;
    private double amount;
    private String category;

    // ✅ Ensure JSON <-> LocalDate works fine
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    // ✅ Removed userId (it comes from the URL path now)

    // Constructors
    public ExpenseRequest() {}

    public ExpenseRequest(String description, double amount, String category, LocalDate date) {
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // Getters & Setters
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
