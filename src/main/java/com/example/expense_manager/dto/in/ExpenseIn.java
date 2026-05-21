package com.example.expense_manager.dto.in;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ExpenseIn {

    @NotNull
    @Size(min = 5, max = 50)
    private String description;

    @NotNull
    private Double amount;

    @NotNull
    private LocalDate date;

    @NotNull
    private Long userId;

    @NotNull
    private Long categoryId;

}
