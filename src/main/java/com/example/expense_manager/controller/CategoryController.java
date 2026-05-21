package com.example.expense_manager.controller;

import com.example.expense_manager.dto.CategoryDTO;
import com.example.expense_manager.dto.in.CategoryIn;
import com.example.expense_manager.service.CategoryService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
@AllArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping(value = "/create", produces = MediaType.APPLICATION_JSON_VALUE)
    public CategoryDTO createNewCategory(@RequestBody @Valid CategoryIn categoryIn){
        return categoryService.createNewCategory(categoryIn);
    }

    @GetMapping(value = "/get-categories", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<CategoryDTO> getAllCategories(){
        return categoryService.getAllCategories();
    }

}
