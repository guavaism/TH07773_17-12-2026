package org.example;

public class XepLoaiHocLuc {
    public String kiemTraHocLuc(int diem) {
        if (diem < 0 || diem > 10)
            throw new IllegalArgumentException("Diem ko dc phep nho hon 0 va lon hon 10");
        if (diem >= 9)
            return "Xuat sac";
        if (diem >= 7)
            return "Gioi";
        if (diem >= 5)
            return "Trung binh";
        return "Yeu";
    }
}
