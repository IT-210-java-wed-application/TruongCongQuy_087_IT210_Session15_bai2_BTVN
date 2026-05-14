package com.re.ss15_b.repository;


import com.re.ss15_b.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;

/**
 * PHÂN TÍCH LOGIC:
 *
 * Vấn đề: Câu lệnh UPDATE không thực thi được là do thiếu 2 Annotation quan trọng:
 *
 * 1. Thiếu @Modifying: Mặc định, @Query trong Spring Data JPA được coi là câu lệnh SELECT.
 * Để thực thi các câu lệnh thay đổi dữ liệu (INSERT, UPDATE, DELETE), ta bắt buộc
 * phải đánh dấu @Modifying để JPA hiểu đây là một thao tác ghi (DML operation).
 *
 * 2. Thiếu @Transactional: Các thao tác thay đổi dữ liệu yêu cầu một Transaction (Giao dịch).
 * Nếu không có Transaction, lệnh UPDATE sẽ bị rollback hoặc không bao giờ được commit
 * Xuống Database, dẫn đến tình trạng "báo thành công nhưng DB không đổi".
 */

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Transactional
    @Modifying
    @Query("UPDATE Order o SET o.status = 'CANCELLED' WHERE o.id = :orderId")
    void cancelFraudulentOrder(@Param("orderId") Long orderId);
}