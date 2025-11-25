package com.financetracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "budgets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Budget {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Category is required")
    @Enumerated(EnumType.STRING)
    private ExpenseCategory category;
    
    @NotNull(message = "Limit is required")
    @DecimalMin(value = "0.01")
    private BigDecimal monthlyLimit;
    
    private int month;
    
    private int year;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}