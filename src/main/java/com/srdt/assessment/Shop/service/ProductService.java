package com.srdt.assessment.Shop.service;

import com.srdt.assessment.Shop.entity.Product;
import com.srdt.assessment.Shop.record.ProductRecord;
import com.srdt.assessment.Shop.repository.CategoryRepository;
import com.srdt.assessment.Shop.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;

    public ProductService(ProductRepository productRepo, CategoryRepository categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }

    private ProductRecord toRecord(Product p) {
        Long catId = (p.getCategory() != null) ? p.getCategory().getCategoryId() : null;
        return new ProductRecord(p.getProductId(), p.getProductName(), p.getProductPrice(), p.getProductSku(), catId);
    }

    public void create(String name, Double price, String sku, Long categoryId) {
        if (categoryRepo.findByIdCategories(categoryId) == null) {
            throw new RuntimeException("Category not found: " + categoryId);
        }

        int rows = productRepo.insertProduct(name, price, sku, categoryId);
        if (rows == 0) {
            throw new RuntimeException("Product insertCategories failed");
        }
    }

    public ProductRecord getById(Long id) {
        Product p = productRepo.findByProductId(id);
        if (p == null) {
            throw new RuntimeException("Product not found: " + id);
        }
        return toRecord(p);
    }

    public List<ProductRecord> getByCategory(Long categoryId) {
        return productRepo.findByCategoryId(categoryId).stream()
                .map(this::toRecord)
                .toList();
    }

    public List<ProductRecord> searchByName(String name) {
        return productRepo.findByProductName(name).stream()
                .map(this::toRecord)
                .toList();
    }

    public void update(Long id, String name, Double price) {
        int rows = productRepo.updateNameAndPrice(id, name, price);
        if (rows == 0) {
            throw new RuntimeException("Product not found: " + id);
        }
    }

    public void delete(Long id) {
        int rows = productRepo.deleteById(id);
        if (rows == 0) {
            throw new RuntimeException("Product not found: " + id);
        }
    }
}
