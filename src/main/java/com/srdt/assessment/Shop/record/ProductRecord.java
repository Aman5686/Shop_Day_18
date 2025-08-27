package com.srdt.assessment.Shop.record;

public record ProductRecord(
        Long productId,
        String productName,
        Double productPrice,
        String productSku,
        Long categoryId
) {}
