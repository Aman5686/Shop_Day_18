package com.srdt.assessment.Shop.controller;

import com.srdt.assessment.Shop.record.ProductRecord;
import com.srdt.assessment.Shop.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public String add(@RequestBody ProductRecord body) {
        service.create(body.productName(), body.productPrice(), body.productSku(), body.categoryId());
        return "Product created";
    }


    @GetMapping("/{id}")
    public ProductRecord getByProductId(@PathVariable Long id) {
        return service.getById(id);
    }


    @GetMapping("/byCategory/{categoryId}")
    public List<ProductRecord> byCategory(@PathVariable Long categoryId) {
        return service.getByCategory(categoryId);
    }


    @GetMapping("/search")
    public List<ProductRecord> search(@RequestParam String name) {
        return service.searchByName(name);
    }


    @PutMapping("/{id}")
    public String update(@PathVariable Long id, @RequestBody ProductRecord body) {
        service.update(id, body.productName(), body.productPrice());
        return "Product updated";
    }


    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Product deleted";
    }
}
