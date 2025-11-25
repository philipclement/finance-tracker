package com.financetracker.repository;

import com.financetracker.entity.Expense;
import com.financetracker.entity.ExpenseCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUserId(Long userId);
    
    List<Expense> findByUserIdAndDateBetween(Long userId, LocalDate startDate, LocalDate endDate);
    
    List<Expense> findByUserIdAndCategory(Long userId, ExpenseCategory category);
    
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user.id = ?1 AND MONTH(e.date) = ?2 AND YEAR(e.date) = ?3")
    BigDecimal getTotalExpensesForMonth(Long userId, int month, int year);
    
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user.id = ?1 AND e.category = ?2 AND MONTH(e.date) = ?3 AND YEAR(e.date) = ?4")
    BigDecimal getTotalExpensesByCategory(Long userId, ExpenseCategory category, int month, int year);
}