package com.example.expense_manager.mapper;

import com.example.expense_manager.dto.ExpenseDTO;
import com.example.expense_manager.dto.in.ExpenseIn;
import com.example.expense_manager.entity.Expense;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {

    ExpenseDTO entityToDTO(Expense expense);

    Expense dtoToEntity(ExpenseIn expenseIn);

    default List<ExpenseDTO> entityToDTOs(List<Expense> expenses){
        return expenses.stream().map(this::entityToDTO).toList();
    }

    default Page<ExpenseDTO> entityToDTOs(Page<Expense> expenses){
        return expenses.map(this::entityToDTO);
    }

}
