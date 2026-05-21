package com.example.expense_manager.service;

import com.example.expense_manager.dto.CategoryDTO;
import com.example.expense_manager.dto.in.CategoryIn;
import com.example.expense_manager.entity.Category;
import com.example.expense_manager.exception.BusinessException;
import com.example.expense_manager.mapper.CategoryMapper;
import com.example.expense_manager.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryDTO createNewCategory(CategoryIn categoryIn){
        if(categoryRepository.existsByName(categoryIn.getName())){
            throw new BusinessException("This category already exists");
        }

        Category category = categoryMapper.dtoToEntity(categoryIn);
        category = categoryRepository.save(category);
        log.info("New category successfully created - id: {}", category.getId());
        return categoryMapper.entityToDTO(category);
    }

    public List<CategoryDTO> getAllCategories(){
        return categoryMapper.entityToDTOs(categoryRepository.findAll());
    }

}
