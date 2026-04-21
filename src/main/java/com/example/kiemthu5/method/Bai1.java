package com.example.kiemthu5.method;

public class Bai1 {
    public int add(int n) {
        int sum = 0;
        // Nếu n < 1 thì khoảng từ 1 đến n không hợp lệ, trả về 0
        if (n < 1) {
            return 0;
        }

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0) {
                sum += i;
            }
        }
        return sum;
    }
}
