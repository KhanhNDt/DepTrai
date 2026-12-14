package com.example.phan1;

public class TinhTongMang {
    public int tinhTong(int[] mang){
        int tong =0;
        for(int so : mang){
            if(so >=1 && so<=1000){
                tong +=so;
            }
        }
        return tong;
    }
}
