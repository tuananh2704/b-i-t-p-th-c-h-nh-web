package com.javaweb2.demo.api;

import com.javaweb2.demo.model.productDTO;
import com.javaweb2.demo.repository.entity.ProductEntity; 
import com.javaweb2.demo.server.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/products") // ✅ BẮT BUỘC: Đặt base path ở cấp độ Class
public class productAPI { // Sửa lỗi chính tả tên lớp ProductAPI

    @Autowired
    private ProductService productService;

    // --- 1. GET ALL / Tìm kiếm (Endpoint: GET /api/products) ---
    @GetMapping 
    public List<productDTO> getProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category
    ) {
        return productService.findAll(name, category);
    }
    
    // --- 2. GET by ID (Endpoint: GET /api/products/{id}) ---
    @GetMapping("/{id}")
    public ResponseEntity<productDTO> getProductById(@PathVariable Long id) {
        ProductEntity entity = productService.findById(id);
        
        if (entity == null) {
            return ResponseEntity.notFound().build(); 
        }
        
        return ResponseEntity.ok(mapEntityToDto(entity)); 
    }
    
    // --- 3. PUT (Endpoint: PUT /api/products/{id}) ---
    @PutMapping("/{id}")
    public ResponseEntity<productDTO> updateProduct(@PathVariable Long id, @RequestBody productDTO productDto) {
        if (!id.equals(productDto.getId())) {
             return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        
        try {
            productDTO updatedDto = productService.updateProduct(productDto);
            return ResponseEntity.ok(updatedDto); 
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); 
        }
    }
    
    // --- Hàm hỗ trợ ánh xạ ---
    private productDTO mapEntityToDto(ProductEntity e) {
        productDTO dto = new productDTO();
        dto.setId(e.getId());
        dto.setMaMatHang(e.getMaMatHang());
        dto.setTenMatHang(e.getTenMatHang());
        dto.setMoTa(e.getMoTa());
        dto.setDonViTinh(e.getDonViTinh());
        dto.setDonGia(e.getDonGia());
        dto.setSoLuongTon(e.getSoLuongTon());
        dto.setImageUrl(e.getImageUrl());
        dto.setCategory(e.getCategory());
        return dto;
    }
}