package com.project.expensetracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.expensetracker.entity.Expense;
import com.project.expensetracker.repository.ExpenseRepository;
import java.time.LocalDate;
//import java.time.Month;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    // Add Expense
    public Expense addExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    // View All Expenses
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // Update Expense
    public Expense updateExpense(Long id, Expense expense) {

    Expense existingExpense =
            expenseRepository.findById(id)
            .orElseThrow(() ->
            new RuntimeException("Expense not found"));

    existingExpense.setDescription(expense.getDescription());
    existingExpense.setAmount(expense.getAmount());
    existingExpense.setCategory(expense.getCategory());
    existingExpense.setExpenseDate(expense.getExpenseDate());

    return expenseRepository.save(existingExpense);
    }

    public void deleteExpense(Long id) {
    expenseRepository.deleteById(id);
    }

    public Double getTotalExpenses() {
    return expenseRepository.findAll()
            .stream()
            .mapToDouble(Expense::getAmount)
            .sum();
    }

    public Double getMonthlySummary(int month) {

    LocalDate start =
            LocalDate.of(
            LocalDate.now().getYear(),
            month,
            1);

    LocalDate end =
            start.withDayOfMonth(
            start.lengthOfMonth());

    return expenseRepository
            .findByExpenseDateBetween(
                    start, end)
            .stream()
            .mapToDouble(Expense::getAmount)
            .sum();
    }
}