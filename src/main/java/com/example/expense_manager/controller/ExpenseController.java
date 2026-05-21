package com.example.expense_manager.controller;

import com.example.expense_manager.dto.ExpenseDTO;
import com.example.expense_manager.dto.in.ExpenseIn;
import com.example.expense_manager.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expense")
@AllArgsConstructor
public class ExpenseController {
    private final ExpenseService expenseService;

    @PostMapping(value = "/create", produces = MediaType.APPLICATION_JSON_VALUE)
    public ExpenseDTO createNewExpense(@RequestBody @Valid ExpenseIn expenseIn){
        return expenseService.createNewExpense(expenseIn);
    }

    @GetMapping(value = "/get-expenses", produces = MediaType.APPLICATION_JSON_VALUE)
    public Page<ExpenseDTO> getAllExpenses(Pageable pageable){
        return expenseService.getAllExpenses(pageable);
    }

    @GetMapping(value = "/find-expenses", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ExpenseDTO> getExpensesByCategory(@RequestParam Long categoryId){
        return expenseService.getExpensesByCategory(categoryId);
    }

    @DeleteMapping(value = "/remove/{expenseId}")
    public void removeExpense(@PathVariable Long expenseId){
        expenseService.removeExpense(expenseId);
    }

}
