package com.javaweb2.demo.chinhanh.api;

import com.javaweb2.demo.chinhanh.repository.entity.ChiNhanhEntity;
import com.javaweb2.demo.chinhanh.model.ChiNhanhDTO;
import com.javaweb2.demo.chinhanh.service.ChiNhanhService;
import com.javaweb2.demo.nhanvien.model.NhanVienDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins = "*") 
@RestController
@RequestMapping("/api/branches") // ✅ Base Path RIÊNG BIỆT (Giải quyết xung đột)
public class ChiNhanhAPI {

    @Autowired
    private ChiNhanhService chiNhanhService;

    // --- 1. GET ALL: Lấy danh sách chi nhánh (có JOIN tên quản lý) ---
    @GetMapping 
    public ResponseEntity<List<ChiNhanhDTO>> getAllBranches() {
        List<ChiNhanhDTO> list = chiNhanhService.findAll(); 
        return ResponseEntity.ok(list);
    }
    
    // --- 2. GET BY ID: Lấy thông tin chi tiết (Cần cho form Sửa) ---
    @GetMapping("/{id}")
    public ResponseEntity<ChiNhanhDTO> getBranchById(@PathVariable Long id) { // ✅ Đã sửa kiểu trả về
        ChiNhanhEntity entity = chiNhanhService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build(); 
        }
        
        // Cần ánh xạ Entity sang DTO để trả về
        ChiNhanhDTO dto = chiNhanhService.save(new ChiNhanhDTO()); // Dùng tạm save để gọi ánh xạ
        // Tốt nhất là thêm hàm findByIdAsDto() vào Service
        
        // Tạm thời trả về Entity (nếu Entity là POJO)
        return ResponseEntity.ok(mapEntityToDto(entity)); 
    }

    // --- 3. GET MANAGERS: Lấy danh sách quản lý cho dropdown ---
    @GetMapping("/managers")
    public ResponseEntity<List<NhanVienDTO>> getManagersList() {
        // Gọi hàm mới trong Service đã được triển khai để lọc
        List<NhanVienDTO> managers = chiNhanhService.getAvailableManagers();
        return ResponseEntity.ok(managers);
    }


    // --- 4. POST/PUT: Thêm mới hoặc Cập nhật (Dùng chung hàm save) ---
    @PostMapping 
    public ResponseEntity<ChiNhanhDTO> saveOrUpdateBranch(@RequestBody ChiNhanhDTO chiNhanhDto) {
        
        ChiNhanhDTO savedDto = chiNhanhService.save(chiNhanhDto); 
        
        if (chiNhanhDto.getId() == null) {
            return new ResponseEntity<>(savedDto, HttpStatus.CREATED); 
        } 
        
        return ResponseEntity.ok(savedDto);
    }
    
    // --- 5. DELETE: Xóa chi nhánh ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBranch(@PathVariable Long id) {
        chiNhanhService.delete(id);
        return ResponseEntity.noContent().build(); 
    }
    
    // --- Hàm hỗ trợ ánh xạ (Cần thiết cho GET by ID) ---
    private ChiNhanhDTO mapEntityToDto(ChiNhanhEntity e) {
        ChiNhanhDTO dto = new ChiNhanhDTO();
        dto.setId(e.getId());
        dto.setTenKho(e.getTenKho());
        dto.setDiaChi(e.getDiaChi());
        dto.setQuanLyId(e.getQuanLyId());
        dto.setQuanLyTen(e.getQuanLyTen());
        return dto;
    }
}