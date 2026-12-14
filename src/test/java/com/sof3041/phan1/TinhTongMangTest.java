package com.sof3041.phan1;

import com.example.phan1.TinhTongMang;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TinhTongMangTest {
    private TinhTongMang tinhTongMang;

    @BeforeEach
    void setUp(){
        tinhTongMang = new TinhTongMang();
    }

    @Test
    @DisplayName("Bien duoi hop le: mang chua dung gia tri 1")
    void testBienDuoi_HopLe_1(){
        int[] mang ={1};
        Assertions.assertEquals(1,tinhTongMang.tinhTong(mang));
    }

    @Test
    @DisplayName("Can bien duoi khong hop le: Mang chua gia tri 0")
    void testBienDuoi_KhongHopLe_0(){
        int[] mang={0};
        Assertions.assertEquals(0,tinhTongMang.tinhTong(mang));
    }

    @Test
    @DisplayName("Vung tuong duong hop le: Toan so nam trong 1 - 1000")
    void testVungTuongDuongHopLe(){
        int[] mang = new int [1000];
        for(int i = 0 ; i < 1000;i++){
            mang[i] = i+1;
        }
        Assertions.assertEquals(500500,tinhTongMang.tinhTong(mang));
    }

}
