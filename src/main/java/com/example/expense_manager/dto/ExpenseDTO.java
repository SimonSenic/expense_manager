package com.example.expense_manager.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ExpenseDTO {
    private Long id;

    private String description;

    private Double amount;

    private LocalDate date;

    private UserDTO user;

    private CategoryDTO category;

}
