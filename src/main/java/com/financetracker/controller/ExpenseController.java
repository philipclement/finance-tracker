package com.financetracker.controller;

import com.financetracker.dto.ExpenseDTO;
import com.financetracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {
    private final ExpenseService expenseService;
    
    @PostMapping("/user/{userId}")
    public ResponseEntity<ExpenseDTO> addExpense(
            @PathVariable Long userId,
            @Valid @RequestBody ExpenseDTO expenseDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(expenseService.addExpense(userId, expenseDTO));
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ExpenseDTO>> getUserExpenses(@PathVariable Long userId) {
        return ResponseEntity.ok(expenseService.getUserExpenses(userId));
    }
    
    @GetMapping("/user/{userId}/range")
    public ResponseEntity<List<ExpenseDTO>> getExpensesByRange(
            @PathVariable Long userId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        return ResponseEntity.ok(expenseService.getExpensesByDateRange(userId, startDate, endDate));
    }
    
    @GetMapping("/user/{userId}/category/{category}")
    public ResponseEntity<List<ExpenseDTO>> getByCategory(
            @PathVariable Long userId,
            @PathVariable String category) {
        return ResponseEntity.ok(expenseService.getExpensesByCategory(userId, category));
    }
    
    @GetMapping("/user/{userId}/monthly-total")
    public ResponseEntity<BigDecimal> getMonthlyTotal(
            @PathVariable Long userId,
            @RequestParam int month,
            @RequestParam int year) {
        return ResponseEntity.ok(expenseService.getMonthlyTotal(userId, month, year));
    }
    
    @GetMapping("/user/{userId}/category-total")
    public ResponseEntity<BigDecimal> getCategoryTotal(
            @PathVariable Long userId,
            @RequestParam String category,
            @RequestParam int month,
            @RequestParam int year) {
        return ResponseEntity.ok(expenseService.getCategoryTotal(userId, category, month, year));
    }
    
    @PutMapping("/{expenseId}")
    public ResponseEntity<ExpenseDTO> updateExpense(
            @PathVariable Long expenseId,
            @Valid @RequestBody ExpenseDTO expenseDTO) {
        return ResponseEntity.ok(expenseService.updateExpense(expenseId, expenseDTO));
    }
    
    @DeleteMapping("/{expenseId}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long expenseId) {
        expenseService.deleteExpense(expenseId);
        return ResponseEntity.noContent().build();
    }
}