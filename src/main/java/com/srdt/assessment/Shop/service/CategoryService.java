package com.srdt.assessment.Shop.service;

import com.srdt.assessment.Shop.entity.Category;
import com.srdt.assessment.Shop.record.CategoryRecord;
import com.srdt.assessment.Shop.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository repo;

    public CategoryService(CategoryRepository repo) {
        this.repo = repo;
    }

    public boolean create(String name) {
        Category existing = repo.findByCategoryName(name);
        if (existing != null) {
            return false;
        } else {
            int rows = repo.insertCategories(name);
            return rows > 0;
        }
    }

    public List<CategoryRecord> getAll() {
        return repo.findAllCategories().stream()
                .map(c -> new CategoryRecord(c.getCategoryId(), c.getCategoryName()))
                .toList();
    }

    public CategoryRecord getById(Long id) {
        Category c = repo.findByIdCategories(id);
        if (c == null) {
            throw new RuntimeException("Category not found: " + id);
        }
        return new CategoryRecord(c.getCategoryId(), c.getCategoryName());
    }

    public boolean update(Long id, String name) {
        int rows = repo.updateCategories(id, name);
        if (rows == 0) {
            return false;
        } else {
            return true;
        }
    }

    public void delete(Long id) {
        int rows = repo.deleteByIdCategories(id);
        if (rows == 0) {
            throw new RuntimeException("Category not found: " + id);
        }
    }
}
