package com.srdt.assessment.Shop.repository;

import com.srdt.assessment.Shop.entity.Product;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ProductRepository extends Repository<Product, Long> {

    @Modifying
    @Transactional
    @Query(value = """
            INSERT INTO products (product_name, product_price, product_sku, category_id)
            VALUES (:name, :price, :sku, :categoryId)
            """, nativeQuery = true)
    int insertProduct(@Param("name") String name,
                      @Param("price") Double price,
                      @Param("sku") String sku,
                      @Param("categoryId") Long categoryId);


    @Query(value = "SELECT * FROM products WHERE product_id = :id", nativeQuery = true)
    Product findByProductId(@Param("id") Long id);


    @Query(value = "SELECT * FROM products WHERE category_id = :categoryId", nativeQuery = true)
    List<Product> findByCategoryId(@Param("categoryId") Long categoryId);


    @Query(value = "SELECT * FROM products WHERE product_name LIKE %:name%", nativeQuery = true)
    List<Product> findByProductName(@Param("name") String name);


    @Modifying
    @Transactional
    @Query(value = "UPDATE products SET product_name = :name, product_price = :price WHERE product_id = :id", nativeQuery = true)
    int updateNameAndPrice(@Param("id") Long id,
                           @Param("name") String name,
                           @Param("price") Double price);


    @Modifying
    @Transactional
    @Query(value = "DELETE FROM products WHERE product_id = :id", nativeQuery = true)
    int deleteById(@Param("id") Long id);
}
