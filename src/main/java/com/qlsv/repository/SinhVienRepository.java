package com.qlsv.repository;

import com.qlsv.entity.SinhVien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SinhVienRepository extends JpaRepository<SinhVien, UUID> {
    Optional<SinhVien> findByMssv(String mssv);
    List<SinhVien> findByHoTenContainingIgnoreCase(String hoTen);
    boolean existsByMssv(String mssv);
    boolean existsByEmail(String email);
}
