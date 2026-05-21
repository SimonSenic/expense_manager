package com.example.expense_manager.service;

import com.example.expense_manager.dto.ExpenseDTO;
import com.example.expense_manager.dto.in.ExpenseIn;
import com.example.expense_manager.entity.Category;
import com.example.expense_manager.entity.Expense;
import com.example.expense_manager.entity.User;
import com.example.expense_manager.exception.NotFoundException;
import com.example.expense_manager.mapper.ExpenseMapper;
import com.example.expense_manager.repository.CategoryRepository;
import com.example.expense_manager.repository.ExpenseRepository;
import com.example.expense_manager.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ExpenseMapper expenseMapper;

    public ExpenseDTO createNewExpense(ExpenseIn expenseIn){
        Expense expense = expenseMapper.dtoToEntity(expenseIn);
        Long userId = expenseIn.getUserId();
        Long categoryId = expenseIn.getCategoryId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(String.format("User not found (userId: %d)", userId)));

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new NotFoundException(String.format("Category does not exist (categoryId: %d)", categoryId)));

        expense.setUser(user);
        expense.setCategory(category);
        expense = expenseRepository.save(expense);
        log.info("New expense successfully added - id: {}", expense.getId());
        return expenseMapper.entityToDTO(expense);
    }

    public Page<ExpenseDTO> getAllExpenses(Pageable pageable){
        return expenseMapper.entityToDTOs(expenseRepository.findAll(pageable));
    }

    public List<ExpenseDTO> getExpensesByCategory(Long categoryId){
        return expenseMapper.entityToDTOs(expenseRepository.findByCategoryId(categoryId));
    }

    public void removeExpense(Long expenseId){
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new NotFoundException(String.format("Expense does not exist (expenseId: %d)", expenseId)));
        expenseRepository.delete(expense);
        log.info("Expense successfully removed (expenseId: {})", expenseId);
    }

}
