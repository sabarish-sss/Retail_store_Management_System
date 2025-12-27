package com.examly.springapp.service;

import com.examly.springapp.model.Product;
import org.springframework.data.domain.Page;
import java.util.List;

public interface ProductService {
    Product addProduct(Product product);
    List<Product> getAllProducts();
    List<Product> getProductByName(String name);
List<Product> getProductsByCategoryName(String categoryName);

    Product getProductById(Long id);
    Product updateProduct(Long id, Product product);
    Page<Product> getProductsPage(int page, int size);
}
