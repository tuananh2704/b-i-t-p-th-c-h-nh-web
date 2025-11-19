package com.javaweb2.demo.repository;

import com.javaweb2.demo.repository.entity.ProductEntity;
import java.util.List;

public interface ProductRepository {

    // Phương thức cũ:
    List<ProductEntity> findAll(String name, String category);

    // ✅ PHƯƠNG THỨC MỚI BỊ THIẾU: Cập nhật sản phẩm
    void update(ProductEntity product); 

    // ✅ PHƯƠNG THỨC MỚI BỊ THIẾU: Tìm kiếm theo ID
    ProductEntity findById(Long id);
}