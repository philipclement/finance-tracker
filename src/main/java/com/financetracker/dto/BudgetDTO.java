package com.financetracker.dto;

import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BudgetDTO {
    private Long id;
    private String category;
    private BigDecimal monthlyLimit;
    private int month;
    private int year;
}