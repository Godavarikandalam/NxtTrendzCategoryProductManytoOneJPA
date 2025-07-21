package com.example.nxttrendz2.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.nxttrendz2.service.CategoryJpaService;
import com.example.nxttrendz2.model.Category;

@RestController
public class CategoryController{

    @Autowired
    public CategoryJpaService categoryService;

    @GetMapping("/categories")
    public ArrayList<Category> getCategories(){
        return categoryService.getCategories();
    }

    @GetMapping("/categories/{categoryId}")
    public Category getCategoryById(@PathVariable("categoryId") int id){
        return categoryService.getCategoryById(id);
    }

    @PostMapping("/categories")
    public Category addCategory(@RequestBody Category category){
        return categoryService.addCategory(category);
    }
    @PutMapping("/categories/{categoryId}")
    public Category updateCategory(@PathVariable("categoryId") int id,@RequestBody Category category){
        return categoryService.updateCategory(id,category);
    }
    @DeleteMapping("/categories/{categoryId}")
    public void deleteCategoryById(@PathVariable("categoryId") int id){
        categoryService.deleteCategoryById(id);
    }
}

