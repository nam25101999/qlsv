package com.qlsv.controller;

import com.qlsv.entity.SinhVien;
import com.qlsv.service.SinhVienService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/sinhvien")
@CrossOrigin("*")
@Tag(name = "Sinh Viên API", description = "Quản lý thông tin sinh viên")
public class SinhVienController {

    @Autowired
    private SinhVienService sinhVienService;

    @GetMapping
    @Operation(summary = "Lấy danh sách tất cả sinh viên")
    public List<SinhVien> getAllStudents() {
        return sinhVienService.getAllStudents();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Lấy thông tin sinh viên theo UUID")
    public ResponseEntity<SinhVien> getStudentById(@PathVariable UUID id) {
        return sinhVienService.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/mssv/{mssv}")
    @Operation(summary = "Lấy thông tin sinh viên theo MSSV")
    public ResponseEntity<SinhVien> getStudentByMssv(@PathVariable String mssv) {
        return sinhVienService.getStudentByMssv(mssv)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Thêm mới sinh viên")
    public ResponseEntity<SinhVien> createStudent(@RequestBody SinhVien sinhVien) {
        try {
            return ResponseEntity.ok(sinhVienService.createStudent(sinhVien));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Cập nhật thông tin sinh viên")
    public ResponseEntity<SinhVien> updateStudent(@PathVariable UUID id, @RequestBody SinhVien studentDetails) {
        try {
            return ResponseEntity.ok(sinhVienService.updateStudent(id, studentDetails));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Xóa sinh viên")
    public ResponseEntity<Void> deleteStudent(@PathVariable UUID id) {
        try {
            sinhVienService.deleteStudent(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    @Operation(summary = "Tìm kiếm sinh viên theo tên")
    public List<SinhVien> searchByName(@RequestParam String name) {
        return sinhVienService.searchByName(name);
    }
}
