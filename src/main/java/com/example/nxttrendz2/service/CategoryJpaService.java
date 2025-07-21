package com.example.nxttrendz2.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import com.example.nxttrendz2.model.Category;
import com.example.nxttrendz2.repository.CategoryJpaRepository;
import com.example.nxttrendz2.repository.CategoryRepository;

@Service
public class CategoryJpaService implements CategoryRepository{

    @Autowired
    private CategoryJpaRepository categoryJpaRepository;

    @Override
    public ArrayList<Category> getCategories(){
        List<Category> categoryList = categoryJpaRepository.findAll();
        ArrayList<Category> categories = new ArrayList<>(categoryList);
        return categories;
    }

    @Override
    public Category getCategoryById(int id){
        try{
            Category category = categoryJpaRepository.findById(id).get();
            return category;
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public Category addCategory(Category category){
        categoryJpaRepository.save(category);
        return category;
    }

    @Override
    public Category updateCategory(int id,Category category){
        try{
            Category existingCategory = categoryJpaRepository.findById(id).get();
            if (category.getName()!=null){
                existingCategory.setName(category.getName());
            }
            if (category.getDescription()!=null){
                existingCategory.setDescription(category.getDescription());
            }
            categoryJpaRepository.save(existingCategory);
            return existingCategory;
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public void deleteCategoryById(int id){
        try{
            categoryJpaRepository.deleteById(id);
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        throw new ResponseStatusException(HttpStatus.NO_CONTENT);
    }
}