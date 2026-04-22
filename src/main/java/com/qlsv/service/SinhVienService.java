package com.qlsv.service;

import com.qlsv.entity.SinhVien;
import com.qlsv.repository.SinhVienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SinhVienService {

    @Autowired
    private SinhVienRepository sinhVienRepository;

    public List<SinhVien> getAllStudents() {
        return sinhVienRepository.findAll();
    }

    public Optional<SinhVien> getStudentById(UUID id) {
        return sinhVienRepository.findById(id);
    }

    public Optional<SinhVien> getStudentByMssv(String mssv) {
        return sinhVienRepository.findByMssv(mssv);
    }

    public SinhVien createStudent(SinhVien sinhVien) {
        if (sinhVienRepository.existsByMssv(sinhVien.getMssv())) {
            throw new RuntimeException("MSSV đã tồn tại: " + sinhVien.getMssv());
        }
        return sinhVienRepository.save(sinhVien);
    }

    public SinhVien updateStudent(UUID id, SinhVien studentDetails) {
        SinhVien student = sinhVienRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên với ID: " + id));

        student.setHoTen(studentDetails.getHoTen());
        student.setNgaySinh(studentDetails.getNgaySinh());
        student.setGioiTinh(studentDetails.getGioiTinh());
        student.setLop(studentDetails.getLop());
        student.setEmail(studentDetails.getEmail());
        student.setSoDienThoai(studentDetails.getSoDienThoai());
        student.setDiaChi(studentDetails.getDiaChi());
        // MSSV is usually unique and shouldn't be changed easily, but we can allow it if needed.
        // student.setMssv(studentDetails.getMssv()); 

        return sinhVienRepository.save(student);
    }

    public void deleteStudent(UUID id) {
        if (!sinhVienRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy sinh viên với ID: " + id);
        }
        sinhVienRepository.deleteById(id);
    }

    public List<SinhVien> searchByName(String name) {
        return sinhVienRepository.findByHoTenContainingIgnoreCase(name);
    }
}
