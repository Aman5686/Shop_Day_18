package com.srdt.assessment.Shop.controller;

import com.srdt.assessment.Shop.record.CategoryRecord;
import com.srdt.assessment.Shop.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    @PostMapping
    public String add(@RequestBody CategoryRecord body) {
        boolean created = service.create(body.categoryName());
        if (created) {
            return "Category created";
        } else {
            return "Category Already Exists";
        }
    }

    @GetMapping
    public List<CategoryRecord> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public CategoryRecord getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public String update(@PathVariable Long id, @RequestBody CategoryRecord body) {
        boolean updated = service.update(id, body.categoryName());
        if (updated) {
            return "Category updated";
        }  else {
            return "Category Not Found with ID " + id;
        }
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Category deleted";
    }
}
