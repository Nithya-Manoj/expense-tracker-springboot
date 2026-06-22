package com.project.expensetracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.expensetracker.entity.Expense;
import com.project.expensetracker.repository.ExpenseRepository;
import java.time.LocalDate;
//import java.time.Month;

import com.project.expensetracker.entity.User;
import com.project.expensetracker.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class ExpenseService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ExpenseRepository expenseRepository;

    // Add Expense
    public Expense addExpense(Expense expense) {

    String username =
            SecurityContextHolder
                    .getContext()
                    .getAuthentication()
                    .getName();

    User user =
            userRepository
                    .findByUsername(username)
                    .orElseThrow(() ->
                            new RuntimeException("User not found"));

    expense.setUser(user);

    return expenseRepository.save(expense);
    }

    // View All Expenses
    public List<Expense> getAllExpenses() {

    String username =
            SecurityContextHolder
                    .getContext()
                    .getAuthentication()
                    .getName();

    User user =
            userRepository
                    .findByUsername(username)
                    .orElseThrow(() ->
                            new RuntimeException("User not found"));

    return expenseRepository.findByUser(user);
    }

    // Update Expense
    public Expense updateExpense(Long id, Expense expense) {

    String username =
            SecurityContextHolder
                    .getContext()
                    .getAuthentication()
                    .getName();

    User user =
            userRepository
                    .findByUsername(username)
                    .orElseThrow(() ->
                            new RuntimeException("User not found"));

    Expense existingExpense =
            expenseRepository
                    .findByIdAndUser(id, user)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Expense not found or access denied"));

    existingExpense.setDescription(
            expense.getDescription());
    existingExpense.setAmount(
            expense.getAmount());
    existingExpense.setCategory(
            expense.getCategory());
    existingExpense.setExpenseDate(
            expense.getExpenseDate());

    return expenseRepository.save(existingExpense);
    }

    public void deleteExpense(Long id) {

    String username =
            SecurityContextHolder
                    .getContext()
                    .getAuthentication()
                    .getName();

    User user =
            userRepository
                    .findByUsername(username)
                    .orElseThrow(() ->
                            new RuntimeException("User not found"));

    Expense expense =
            expenseRepository
                    .findByIdAndUser(id, user)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Expense not found or access denied"));

    expenseRepository.delete(expense);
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