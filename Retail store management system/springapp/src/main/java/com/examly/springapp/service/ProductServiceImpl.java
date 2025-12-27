package com.examly.springapp.service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepo repo;

    public ProductServiceImpl(ProductRepo repo) {
        this.repo = repo;
    }

    public Product addProduct(Product product) {
        return repo.save(product);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProductById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Product updateProduct(Long id, Product product) {
        product.setProductId(id);
        return repo.save(product);
    }

    public Page<Product> getProductsPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("productId"));
        return repo.findAll(pageable);
    }
    @Override
public List<Product> getProductByName(String name) {
    return repo.findByProductName(name);
}


@Override
public List<Product> getProductsByCategoryName(String categoryName) {
    return repo.findByCategory_CategoryName(categoryName);
}

}
