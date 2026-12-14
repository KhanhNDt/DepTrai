package com.sof3041.phan2;

import com.example.phan2.SinhVien;
import com.example.phan2.SinhVienService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class SinhVienServiceTest {
    private SinhVienService service;

    @BeforeEach
    void setUp(){
        service = new SinhVienService();
        service.them(new SinhVien("SV001","Nguyen Van A",20,7.5f,4,"CNTT"));
    }
    @Test
    @DisplayName("Bien duoi hop le: sua diem = 0.0")
    void testSuaDiem_BienDuoi_0(){
        SinhVien svMoi = new SinhVien("SV001","Nguyen Van A",20,0.0f,4,"CNTT");
        service.sua( svMoi );
        Assertions.assertEquals(0.0f,service.timTheoMa("SV001").getDiemTrungBinh());
    }
    @Test
    @DisplayName("Validate: maSV de trong -> nem ngoai le")
    void testValidate_MaSVTrong(){
        SinhVien svMoi = new SinhVien("","Nguyen Van A",20,9.0f,4,"CNTT");
        Assertions.assertThrows(IllegalArgumentException.class, () -> service.sua(svMoi));
    }
}
