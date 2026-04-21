package com.example.kiemthu5.method;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Bai1Test {
    static Bai1 bai1;

    @BeforeAll
    static void setUpBeforeAll(){
        System.out.println("set up before all");
        bai1 = new Bai1();
    }
    @Test
    @DisplayName("Test tong chia het cho 3 voi n = 10 (Gia tri duong binh thuong)")
    void testTongChiaHetCho3_VoiNLonHon3() {
        // Từ 1 đến 10 có các số chia hết cho 3 là: 3, 6, 9
        // Tổng = 3 + 6 + 9 = 18
        int result = bai1.add(10);
        Assertions.assertEquals(18, result);
    }

    @Test
    @DisplayName("Test tong chia het cho 3 voi n = 2 (Khong co so nao)")
    void testTongChiaHetCho3_VoiNNhoHon3() {
        // Từ 1 đến 2 không có số nào chia hết cho 3 -> Tổng = 0
        int result = bai1.add(2);
        Assertions.assertEquals(0, result);
    }

    @Test
    @DisplayName("Test tong chia het cho 3 voi n = 0")
    void testTongChiaHetCho3_VoiNBang0() {
        // n = 0 không tạo thành khoảng từ 1 đến n hợp lệ -> Tổng = 0
        int result = bai1.add(0);
        Assertions.assertEquals(0, result);
    }

    @Test
    @DisplayName("Test tong chia het cho 3 voi n la so am (-5)")
    void testTongChiaHetCho3_VoiNLaSoAm() {
        // Đề bài cho n là số nguyên bất kỳ, nếu n là số âm thì khoảng [1, n] không tính -> Tổng = 0
        int result = bai1.add(-5);
        Assertions.assertEquals(0, result);
    }

    // --- CÁC TEST CASE MẪU CỦA BẠN (GIỮ NGUYÊN FORM) ---



    @Test
    @DisplayName("assertNull")
    void test_assertNull() {
        Assertions.assertNull(null);
    }

    @Test
    @DisplayName("assertNotNull")
    void test_assertNotNull() {
        Assertions.assertNotNull(1);
    }

    @Test
    @DisplayName("assertSame")
    void test_assertSame() {
        Assertions.assertSame("Hi", "Hi");
    }

    @Test
    @DisplayName("assertNotSame")
    void test_assertNotSame() {
        Assertions.assertNotSame("Hi", "Hello");
    }

    @Test
    @DisplayName("assertTrue")
    void test_assertTrue() {
        Assertions.assertTrue(3 > 0);
    }

}
