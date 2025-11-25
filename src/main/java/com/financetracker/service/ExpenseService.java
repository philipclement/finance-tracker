package com.financetracker.service;

import com.financetracker.dto.ExpenseDTO;
import com.financetracker.entity.Expense;
import com.financetracker.entity.ExpenseCategory;
import com.financetracker.entity.User;
import com.financetracker.repository.ExpenseRepository;
import com.financetracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    
    public ExpenseDTO addExpense(Long userId, ExpenseDTO expenseDTO) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Expense expense = Expense.builder()
            .description(expenseDTO.getDescription())
            .amount(expenseDTO.getAmount())
            .category(ExpenseCategory.valueOf(expenseDTO.getCategory()))
            .date(expenseDTO.getDate())
            .recurring(expenseDTO.isRecurring())
            .user(user)
            .build();
        
        Expense saved = expenseRepository.save(expense);
        return mapToDTO(saved);
    }
    
    public List<ExpenseDTO> getUserExpenses(Long userId) {
        return expenseRepository.findByUserId(userId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<ExpenseDTO> getExpensesByDateRange(Long userId, LocalDate startDate, LocalDate endDate) {
        return expenseRepository.findByUserIdAndDateBetween(userId, startDate, endDate)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<ExpenseDTO> getExpensesByCategory(Long userId, String category) {
        return expenseRepository.findByUserIdAndCategory(userId, ExpenseCategory.valueOf(category))
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public BigDecimal getMonthlyTotal(Long userId, int month, int year) {
        BigDecimal total = expenseRepository.getTotalExpensesForMonth(userId, month, year);
        return total != null ? total : BigDecimal.ZERO;
    }
    
    public BigDecimal getCategoryTotal(Long userId, String category, int month, int year) {
        BigDecimal total = expenseRepository.getTotalExpensesByCategory(userId, 
            ExpenseCategory.valueOf(category), month, year);
        return total != null ? total : BigDecimal.ZERO;
    }
    
    public ExpenseDTO updateExpense(Long expenseId, ExpenseDTO expenseDTO) {
        Expense expense = expenseRepository.findById(expenseId)
            .orElseThrow(() -> new RuntimeException("Expense not found"));
        
        expense.setDescription(expenseDTO.getDescription());
        expense.setAmount(expenseDTO.getAmount());
        expense.setCategory(ExpenseCategory.valueOf(expenseDTO.getCategory()));
        expense.setDate(expenseDTO.getDate());
        
        Expense updated = expenseRepository.save(expense);
        return mapToDTO(updated);
    }
    
    public void deleteExpense(Long expenseId) {
        expenseRepository.deleteById(expenseId);
    }
    
    private ExpenseDTO mapToDTO(Expense expense) {
        return ExpenseDTO.builder()
            .id(expense.getId())
            .description(expense.getDescription())
            .amount(expense.getAmount())
            .category(expense.getCategory().toString())
            .date(expense.getDate())
            .recurring(expense.isRecurring())
            .build();
    }
}