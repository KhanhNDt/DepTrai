package com.example.phan2;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private final List<SinhVien> danhSach = new ArrayList<>();

    public void them(SinhVien sv){
        danhSach.add(sv);
    }

    public SinhVien timTheoMa(String maSV){
        for(SinhVien sv : danhSach){
            if(sv.getMaSV().equals(maSV)){
                return sv;
            }
        }
        return null;
    }

    public void sua(SinhVien svMoi){

        if(svMoi ==null){
            throw new IllegalArgumentException("Sinh vien khong duoc null");
        }
        if(laChuoiRong(svMoi.getMaSV())){
            throw new IllegalArgumentException("Ma sinh vien khong duoc de trong");
        }
        if(laChuoiRong(svMoi.getTen())){
            throw new IllegalArgumentException("Ten sinh vien khong duoc de trong");
        }
        if(laChuoiRong(svMoi.getChuyenNganh())){
            throw new IllegalArgumentException("Chuyen Nganh khong duoc de trong");
        }
        if(svMoi.getTuoi() <=0){
            throw new IllegalArgumentException("Tuoi pai lon hon 0");
        }
        if(svMoi.getKyHoc() <=0 ||svMoi.getKyHoc()>8){
            throw new IllegalArgumentException("KyHoc pai lon hon 0 va nho hon 9");
        }
        if(svMoi.getDiemTrungBinh() <0 ||svMoi.getDiemTrungBinh()>10) {
            throw new IllegalArgumentException("Diem Trung pai lon hon 0");
        }

        SinhVien svCanSua = timTheoMa(svMoi.getMaSV());
        if(svCanSua==null){
            throw new IllegalArgumentException("Khong tim thay sinh vien co ma: "+svMoi.getMaSV());
        }

        svCanSua.setTen(svMoi.getTen());
        svCanSua.setTuoi(svMoi.getTuoi());
        svCanSua.setDiemTrungBinh(svMoi.getDiemTrungBinh());
        svCanSua.setKyHoc(svMoi.getKyHoc());
        svCanSua.setChuyenNganh(svMoi.getChuyenNganh());
    }
    private boolean laChuoiRong(String s){
        return s==null || s.trim().isEmpty();
    }
}
