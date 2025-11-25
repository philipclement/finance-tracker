package com.financetracker.controller;

import com.financetracker.dto.BudgetDTO;
import com.financetracker.service.BudgetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/budgets")
@RequiredArgsConstructor
public class BudgetController {
    private final BudgetService budgetService;
    
    @PostMapping("/user/{userId}")
    public ResponseEntity<BudgetDTO> createBudget(
            @PathVariable Long userId,
            @Valid @RequestBody BudgetDTO budgetDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(budgetService.createBudget(userId, budgetDTO));
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BudgetDTO>> getUserBudgets(@PathVariable Long userId) {
        return ResponseEntity.ok(budgetService.getUserBudgets(userId));
    }
    
    @GetMapping("/user/{userId}/remaining")
    public ResponseEntity<BigDecimal> getRemainingBudget(
            @PathVariable Long userId,
            @RequestParam String category,
            @RequestParam int month,
            @RequestParam int year) {
        return ResponseEntity.ok(budgetService.getRemainingBudget(userId, category, month, year));
    }
}