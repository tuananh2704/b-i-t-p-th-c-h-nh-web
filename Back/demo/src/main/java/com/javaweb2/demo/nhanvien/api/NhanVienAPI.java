package com.javaweb2.demo.nhanvien.api;

import com.javaweb2.demo.nhanvien.repository.entity.NhanVienEntity;
import com.javaweb2.demo.nhanvien.model.NhanVienDTO;
import com.javaweb2.demo.nhanvien.service.NhanVienService; // Import Service Interface
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*") // Cho phép Frontend (React) truy cập
@RestController
@RequestMapping("/api/nhanvien") // Base path: /api/nhanvien
public class NhanVienAPI {

    @Autowired
    private NhanVienService nhanVienService;
    
    // --- Hàm hỗ trợ Ánh xạ Entity -> DTO (Cần cho GET by ID) ---
    private NhanVienDTO mapEntityToDto(NhanVienEntity entity) {
        NhanVienDTO dto = new NhanVienDTO();
        dto.setId(entity.getId());
        dto.setMaNv(entity.getMaNv());
        dto.setHoTen(entity.getHoTen());
        dto.setChucVu(entity.getChucVu());
        dto.setNgaySinh(entity.getNgaySinh());
        dto.setDiaChi(entity.getDiaChi());
        dto.setSdt(entity.getSdt());
        dto.setEmail(entity.getEmail());
        dto.setLuong(entity.getLuong());
        return dto;
    }


    // =================================================================
    // ✅ 1. GET ALL: Lấy danh sách nhân viên
    // =================================================================
    @GetMapping 
    public ResponseEntity<List<NhanVienDTO>> getAllNhanVien() {
        List<NhanVienDTO> list = nhanVienService.findAll();
        return ResponseEntity.ok(list);
    }
    
    // =================================================================
    // ✅ 2. GET BY ID: Lấy thông tin chi tiết (Cần thiết cho form Sửa)
    // =================================================================
    @GetMapping("/{id}")
    public ResponseEntity<NhanVienDTO> getNhanVienById(@PathVariable Long id) {
        NhanVienEntity entity = nhanVienService.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build(); // Trả về 404
        }
        // Trả về DTO
        return ResponseEntity.ok(mapEntityToDto(entity));
    }

    // =================================================================
    // ✅ 3. POST/PUT: Thêm mới hoặc Cập nhật (Sử dụng cùng hàm save trong Service)
    // =================================================================
    @PostMapping // Dùng cho cả POST (Thêm mới) và PUT (Cập nhật)
    public ResponseEntity<NhanVienDTO> saveOrUpdateNhanVien(@RequestBody NhanVienDTO nhanVienDto) {
        
        // Service sẽ tự quyết định là INSERT (nếu ID null) hay UPDATE (nếu ID có)
        NhanVienDTO savedDto = nhanVienService.save(nhanVienDto);
        
        // Nếu là thêm mới, trả về 201 Created
        if (nhanVienDto.getId() == null) {
            return new ResponseEntity<>(savedDto, HttpStatus.CREATED); 
        } 
        
        // Nếu là cập nhật, trả về 200 OK
        return ResponseEntity.ok(savedDto);
    }
    
    // Lưu ý: Chúng ta dùng @PostMapping chung cho cả 2 thao tác, 
    // nhưng nếu bạn muốn chuẩn RESTful hơn thì có thể dùng @PutMapping riêng như sau:
    /*
    @PutMapping("/{id}")
    public ResponseEntity<NhanVienDTO> updateNhanVien(@PathVariable Long id, @RequestBody NhanVienDTO nhanVienDto) {
        if (!id.equals(nhanVienDto.getId())) {
             return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        NhanVienDTO updatedDto = nhanVienService.save(nhanVienDto); 
        return ResponseEntity.ok(updatedDto);
    }
    */
    
    // =================================================================
    // ✅ 4. DELETE: Xóa nhân viên
    // =================================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNhanVien(@PathVariable Long id) {
        nhanVienService.delete(id);
        return ResponseEntity.noContent().build(); // Trả về 204 No Content
    }
}