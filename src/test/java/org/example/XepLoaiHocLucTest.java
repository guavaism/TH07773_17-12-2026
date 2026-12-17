package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class XepLoaiHocLucTest {
    private XepLoaiHocLuc xepLoaiHocLuc;
    @BeforeEach
    void setUp() {
        xepLoaiHocLuc = new XepLoaiHocLuc();
    }
    @Test
    public void HL_bien0() {
        String thucTe = xepLoaiHocLuc.kiemTraHocLuc(0);
        String mongMuon = "Yeu";
        assertEquals(thucTe, mongMuon);
    }
    @Test
    public void HL_bien1() {
        String thucTe = xepLoaiHocLuc.kiemTraHocLuc(1);
        String mongMuon = "Yeu";
        assertEquals(thucTe, mongMuon);
    }
    @Test
    public void HL_bien9() {
        String thucTe = xepLoaiHocLuc.kiemTraHocLuc(9);
        String mongMuon = "Xuat sac";
        assertEquals(thucTe, mongMuon);
    }
    @Test
    public void HL_bien10() {
        String thucTe = xepLoaiHocLuc.kiemTraHocLuc(10);
        String mongMuon = "Xuat sac";
        assertEquals(thucTe, mongMuon);
    }
    @Test
    public void HL_tuongDuong() {
        String thucTe = xepLoaiHocLuc.kiemTraHocLuc(5);
        String mongMuon = "Trung binh";
        assertEquals(thucTe, mongMuon);
    }
    @Test
    public void KHL_duoiBien() {
        assertThrows(IllegalArgumentException.class, ()->{xepLoaiHocLuc.kiemTraHocLuc(-1);});
    }
    @Test
    public void HL_trenBien() {
        assertThrows(IllegalArgumentException.class, ()->{xepLoaiHocLuc.kiemTraHocLuc(11);});
    }
}