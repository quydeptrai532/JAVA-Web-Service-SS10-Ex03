package com.example.ex03.repository;

import com.example.ex03.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    // Kiểm kê kho: Lọc sản phẩm sắp hết
    List<Product> findByQuantityLessThan(Long threshold);

    // Xuất kho: BẮT BUỘC dùng @Modifying & @Query theo yêu cầu đề bài
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = p.quantity - :exportQty WHERE p.sku = :sku")
    void decreaseQuantity(@Param("sku") String sku, @Param("exportQty") Long exportQty);

    // Nhập kho
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = p.quantity + :importQty WHERE p.sku = :sku")
    void increaseQuantity(@Param("sku") String sku, @Param("importQty") Long importQty);
}