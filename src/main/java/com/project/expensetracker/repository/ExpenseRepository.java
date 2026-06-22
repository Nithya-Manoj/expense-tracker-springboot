package com.project.expensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.expensetracker.entity.Expense;
import java.time.LocalDate;
import java.util.List;
import com.project.expensetracker.entity.User;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByExpenseDateBetween(
        LocalDate startDate,
        LocalDate endDate);
    List<Expense> findByUser(User user);
}