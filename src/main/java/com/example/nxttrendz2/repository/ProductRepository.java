package com.example.nxttrendz2.repository;
import com.example.nxttrendz2.model.Product;
import java.util.*;
import com.example.nxttrendz2.model.Category;

public interface ProductRepository{

    ArrayList<Product> getProducts();
    Product getProductById(int id);
    Category getCategoryById(int id);
    Product addProduct(Product product);
    Product updateProduct(int id,Product product);
    void deleteProductById(int id);
}
