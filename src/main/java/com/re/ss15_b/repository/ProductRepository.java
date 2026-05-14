package com.re.ss15_b.repository;


import com.re.ss15_b.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * PHÂN TÍCH LOGIC:
 *
 * 1. Sai sót về điều kiện giá: Từ khóa "LessThan" chỉ tương ứng với toán tử "<".
 * Theo nghiệp vụ "nhỏ hơn hoặc bằng", ta phải dùng "LessThanEqual" (<=).
 * Điều này giải thích tại sao sản phẩm giá đúng 10.000.000 VNĐ bị mất.
 *
 * 2. Thiếu điều kiện tồn kho: Hàm cũ hoàn toàn bỏ qua thuộc tính "stockQuantity".
 * Quy tắc bắt buộc là sản phẩm phải còn hàng (stockQuantity > 0).
 */


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double maxPrice,
            Integer stockQuantity
    );
}


