package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService baiHatService;
    @BeforeEach
    void setUp() {
        baiHatService = new BaiHatService();
    }
    @Test
    public void HL_bien2_00() {
        BaiHat bh = new BaiHat("sp01", "abc", "Hai", 2.00f, "ngau nhien");
        assertTrue(baiHatService.themBH(bh));
    }
    @Test
    public void HL_bien2_10() {
        BaiHat bh = new BaiHat("sp01", "abc", "Hai", 2.10f, "ngau nhien");
        assertTrue(baiHatService.themBH(bh));
    }
    @Test
    public void HL_bien5_00() {
        BaiHat bh = new BaiHat("sp01", "abc", "Hai", 5.00f, "ngau nhien");
        assertTrue(baiHatService.themBH(bh));
    }
    @Test
    public void HL_bien5_59() {
        BaiHat bh = new BaiHat("sp01", "abc", "Hai", 5.59f, "ngau nhien");
        assertTrue(baiHatService.themBH(bh));
    }
    @Test
    public void KHL_duoiBien() {
        BaiHat bh = new BaiHat("sp01", "abc", "Hai", 1.59f, "ngau nhien");
        assertThrows(IllegalArgumentException.class, ()->{baiHatService.themBH(bh);});
    }
    @Test
    public void KHL_bien6_00() {
        BaiHat bh = new BaiHat("sp01", "abc", "Hai", 6.00f, "ngau nhien");
        assertThrows(IllegalArgumentException.class, ()->{baiHatService.themBH(bh);});
    }
    @Test
    public void KHL_maTrong() {
        BaiHat bh = new BaiHat("", "abc", "Hai", 4.00f, "ngau nhien");
        assertThrows(IllegalArgumentException.class, ()->{baiHatService.themBH(bh);});
    }
    @Test
    public void HL_tenTrong() {
        BaiHat bh = new BaiHat("sp01", "", "Hai", 4.00f, "ngau nhien");
        assertThrows(IllegalArgumentException.class, ()->{baiHatService.themBH(bh);});
    }
    @Test
    public void HL_tenCaSiTrong() {
        BaiHat bh = new BaiHat("sp01", "abc", "", 4.00f, "ngau nhien");
        assertThrows(IllegalArgumentException.class, ()->{baiHatService.themBH(bh);});
    }
    @Test
    public void HL_theLoaiTrong() {
        BaiHat bh = new BaiHat("sp01", "abc", "Hai", 4.00f, "");
        assertThrows(IllegalArgumentException.class, ()->{baiHatService.themBH(bh);});
    }
}