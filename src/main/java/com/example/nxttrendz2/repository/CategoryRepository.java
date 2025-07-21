package com.example.nxttrendz2.repository;
import com.example.nxttrendz2.model.Category;
import java.util.*;

public interface CategoryRepository{

    ArrayList<Category> getCategories();
    Category getCategoryById(int id);
    Category addCategory(Category category);
    Category updateCategory(int id,Category category);
    void deleteCategoryById(int id);
}
