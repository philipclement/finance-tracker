package com.financetracker.service;

import com.financetracker.dto.BudgetDTO;
import com.financetracker.entity.Budget;
import com.financetracker.entity.ExpenseCategory;
import com.financetracker.entity.User;
import com.financetracker.repository.BudgetRepository;
import com.financetracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BudgetService {
    private final BudgetRepository budgetRepository;
    private final UserRepository userRepository;
    private final ExpenseService expenseService;
    
    public BudgetDTO createBudget(Long userId, BudgetDTO budgetDTO) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Budget budget = Budget.builder()
            .category(ExpenseCategory.valueOf(budgetDTO.getCategory()))
            .monthlyLimit(budgetDTO.getMonthlyLimit())
            .month(budgetDTO.getMonth())
            .year(budgetDTO.getYear())
            .user(user)
            .build();
        
        Budget saved = budgetRepository.save(budget);
        return mapToDTO(saved);
    }
    
    public List<BudgetDTO> getUserBudgets(Long userId) {
        return budgetRepository.findByUserId(userId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public BudgetDTO getBudgetStatus(Long userId, String category, int month, int year) {
        Budget budget = budgetRepository.findByUserIdAndCategoryAndMonthAndYear(userId, 
            ExpenseCategory.valueOf(category), month, year)
            .orElseThrow(() -> new RuntimeException("Budget not found"));
        
        return mapToDTO(budget);
    }
    
    public BigDecimal getRemainingBudget(Long userId, String category, int month, int year) {
        Budget budget = budgetRepository.findByUserIdAndCategoryAndMonthAndYear(userId, 
            ExpenseCategory.valueOf(category), month, year)
            .orElseThrow(() -> new RuntimeException("Budget not found"));
        
        BigDecimal spent = expenseService.getCategoryTotal(userId, category, month, year);
        return budget.getMonthlyLimit().subtract(spent);
    }
    
    private BudgetDTO mapToDTO(Budget budget) {
        return BudgetDTO.builder()
            .id(budget.getId())
            .category(budget.getCategory().toString())
            .monthlyLimit(budget.getMonthlyLimit())
            .month(budget.getMonth())
            .year(budget.getYear())
            .build();
    }
}