package com.srdt.assessment.Shop.repository;

import com.srdt.assessment.Shop.entity.Category;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CategoryRepository extends Repository<Category, Long> {


    @Modifying
    @Transactional
    @Query(value = "INSERT INTO categories (category_name) VALUES (:name)", nativeQuery = true)
    int insertCategories(@Param("name") String name);

    @Query(value = "SELECT * FROM categories WHERE category_name = :name", nativeQuery = true)
    Category findByCategoryName(@Param("name") String name);


    @Query(value = "SELECT * FROM categories", nativeQuery = true)
    List<Category> findAllCategories();


    @Query(value = "SELECT * FROM categories WHERE category_id = :id", nativeQuery = true)
    Category findByIdCategories(@Param("id") Long id);


    @Modifying
    @Transactional
    @Query(value = "UPDATE categories SET category_name = :name WHERE category_id = :id", nativeQuery = true)
    int updateCategories(@Param("id") Long id, @Param("name") String name);


    @Modifying
    @Transactional
    @Query(value = "DELETE FROM categories WHERE category_id = :id", nativeQuery = true)
    int deleteByIdCategories(@Param("id") Long id);
}
