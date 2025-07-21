package com.example.nxttrendz2.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

import com.example.nxttrendz2.model.Product;
import com.example.nxttrendz2.model.Category;
import com.example.nxttrendz2.repository.CategoryJpaRepository;
import com.example.nxttrendz2.repository.ProductJpaRepository;
import com.example.nxttrendz2.repository.ProductRepository;

@Service
public class ProductJpaService implements ProductRepository{

    @Autowired
    private ProductJpaRepository productJpaRepository;

    @Autowired
    private CategoryJpaRepository categoryJpaRepository;

    @Override
    public ArrayList<Product> getProducts(){
        List<Product> productList = productJpaRepository.findAll();
        ArrayList<Product> products = new ArrayList<>(productList);
        return products;
    }

    @Override
    public Product getProductById(int id){
        try{
            Product product = productJpaRepository.findById(id).get();
            return product;
        }
        catch (Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public Category getCategoryById(int id){
        try{
            Product product = productJpaRepository.findById(id).get();
            Category category = product.getCategory();
            return category;
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public Product addProduct(Product product){
        Category category = product.getCategory();
        int categoryId = category.getId();
        try{
            Category newCategory = categoryJpaRepository.findById(categoryId).get();
            product.setCategory(newCategory);
            productJpaRepository.save(product);
            return product;
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Wrong categoryId");
        }
    }

    @Override
    public Product updateProduct(int id,Product product){
        try{
            Product existingProduct = productJpaRepository.findById(id).get();
            if (product.getName()!=null){
                existingProduct.setName(product.getName());
            }
            if (product.getDescription()!=null){
                existingProduct.setDescription(product.getDescription());
            }
            if (product.getPrice()!=null){
                existingProduct.setPrice(product.getPrice());
            }
            if (product.getCategory()!=null){
                Category category = product.getCategory();
                int categoryId = category.getId();
                Category newCategory = categoryJpaRepository.findById(categoryId).get();
                existingProduct.setCategory(newCategory);
            }
            productJpaRepository.save(existingProduct);
            return existingProduct;
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public void deleteProductById(int id){
        try{
            productJpaRepository.deleteById(id);
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        throw new ResponseStatusException(HttpStatus.NO_CONTENT);
    }
}