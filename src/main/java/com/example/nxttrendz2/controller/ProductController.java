package com.example.nxttrendz2.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.nxttrendz2.service.ProductJpaService;
import com.example.nxttrendz2.model.Product;
import com.example.nxttrendz2.model.Category;

@RestController
public class ProductController{

    @Autowired
    public ProductJpaService productService;

    @GetMapping("/categories/products")
    public ArrayList<Product> getProducts(){
        return productService.getProducts();
    }
    @GetMapping("/categories/products/{productId}")
    public Product getProductById(@PathVariable("productId") int id){
        return productService.getProductById(id);
    }
    @GetMapping("/products/{productId}/category")
    public Category getCategoryById(@PathVariable("productId") int id){
        return productService.getCategoryById(id);
    }

    @PostMapping("/categories/products")
    public Product addProduct(@RequestBody Product product){
        return productService.addProduct(product);
    }

    @PutMapping("/categories/products/{productId}")
    public Product updateProduct(@PathVariable("productId") int id,@RequestBody Product product){
        return productService.updateProduct(id,product);
    }

    @DeleteMapping("/categories/products/{productId}")
    public void deleteProductById(@PathVariable("productId") int id){
        productService.deleteProductById(id);
    }
}