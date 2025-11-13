package com.thang.draft;

public class GreedyAlgo {

    public static int findGCD(int a, int b) {
        // Thuật toán tham lam: giảm dần giá trị lớn hơn cho đến khi tìm được USCLN
        while (a != b) {
            if (a > b) {
                a -= b; // Giảm số lớn hơn
            } else {
                b -= a; // Giảm số lớn hơn
            }
        }
        return a; // Hoặc b (vì a == b tại điểm này)
    }

    public static void main(String[] args) {
        System.out.println(findGCD(56, 98)); // Output: 14
    }

}
