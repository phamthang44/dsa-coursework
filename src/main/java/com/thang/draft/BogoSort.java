package com.thang.draft;

import java.util.Arrays;
import java.util.Random;

public class BogoSort {
    private static final Random random = new Random();

    // Kiểm tra xem mảng đã được sắp xếp chưa
    private static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) return false;
        }
        return true;
    }

    // Trộn ngẫu nhiên mảng
    private static void shuffle(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int randomIndex = random.nextInt(arr.length);
            int temp = arr[i];
            arr[i] = arr[randomIndex];
            arr[randomIndex] = temp;
        }
    }

    // Thuật toán BogoSort
    public static void bogoSort(int[] arr) {
        int attempt = 0;
        while (!isSorted(arr)) {
            attempt++;
            shuffle(arr);
//            System.out.println("Lần thử " + attempt + ": " + Arrays.toString(arr));
        }
        System.out.println("✅ Đã sắp xếp sau " + attempt + " lần thử!");
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5};
        System.out.println("Mảng ban đầu: " + Arrays.toString(arr));
        long start = System.nanoTime();
        bogoSort(arr);
        long end = System.nanoTime();
        System.out.println("Kết quả cuối: " + Arrays.toString(arr));
        System.out.println("BogoSort time: " + (end - start) / 1_000_000.0 + " ms");
    }

    private static int[] randomArray(int size) {
        int[] arr = new int[size];
        java.util.Random rand = new java.util.Random();
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(10);
        }
        return arr;
    }
}
