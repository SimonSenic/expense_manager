package com.example.expense_manager.mapper;

import com.example.expense_manager.dto.CategoryDTO;
import com.example.expense_manager.dto.in.CategoryIn;
import com.example.expense_manager.entity.Category;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryDTO entityToDTO(Category category);

    Category dtoToEntity(CategoryIn categoryIn);

    default List<CategoryDTO> entityToDTOs(List<Category> categories){
        return categories.stream().map((this::entityToDTO)).toList();
    }
}
