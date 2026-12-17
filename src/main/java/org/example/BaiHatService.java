package org.example;

import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    List<BaiHat> baiHatList = new ArrayList<>();
    public boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
    public boolean themBH(BaiHat bh) {
        if (bh == null) {
            throw new IllegalArgumentException("Bai hat ko dc de trong");
        }
        if (isBlank(bh.getMa()) || isBlank(bh.getTen()) || isBlank(bh.getTenCaSi()) || isBlank(bh.getTheLoai())) {
            throw new IllegalArgumentException("Cac truong bai hat ko dc de trong");
        }
        if (bh.getThoiLuong() < 2.00f || bh.getThoiLuong() > 5.59f) {
            throw new IllegalArgumentException("Thoi luong bai hat chi tu 2 phut den 5 phut 59 giay");
        }
        return true;
    }
}
