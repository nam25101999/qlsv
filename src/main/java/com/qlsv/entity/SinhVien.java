package com.qlsv.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "sinh_vien")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SinhVien {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String mssv;

    @Column(nullable = false)
    private String hoTen;

    private LocalDate ngaySinh;

    private String gioiTinh;

    private String lop;

    @Column(unique = true)
    private String email;

    private String soDienThoai;

    private String diaChi;
}
