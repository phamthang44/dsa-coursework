package com.thang.draft;

import java.util.Arrays;
import java.util.Random;

public class QuickSort {
    public static void quickSort(int[] arr, int left, int right) {
        if (left < right) {
            int pivotIndex = partition(arr, left, right);
            System.out.println("=> Pivot " + arr[pivotIndex] + " cố định tại vị trí " + pivotIndex);
            System.out.println("--------------------------------");
            quickSort(arr, left, pivotIndex - 1);   // Sắp xếp phần bên trái
            quickSort(arr, pivotIndex + 1, right);  // Sắp xếp phần bên phải
        }
    }

    private static int partition(int[] arr, int left, int right) {
        int pivot = arr[right];  // chọn pivot là phần tử cuối
        int i = left - 1;
        System.out.println("Bắt đầu partition: " + Arrays.toString(arr));
        System.out.println("Pivot = " + pivot + " (ở vị trí " + right + ")");

        for (int j = left; j < right; j++) {
            System.out.printf("  So sánh arr[%d]=%d với pivot=%d -> ", j, arr[j], pivot);
            if (arr[j] <= pivot) {
                i++;
                // Hoán đổi arr[i] và arr[j]
                if (i != j) {
                    System.out.printf("Swap arr[%d]=%d ↔ arr[%d]=%d\n", i, arr[i], j, arr[j]);
                } else {
                    System.out.println("Không cần swap (cùng vị trí)");
                }
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                System.out.println("  Sau swap: " + Arrays.toString(arr));
            } else {
                System.out.println("Không swap (vì lớn hơn pivot)");
            }
        }

        // Đưa pivot về đúng vị trí
        System.out.printf("Đưa pivot %d về đúng vị trí (swap arr[%d] ↔ arr[%d])\n", pivot, i + 1, right);
        int temp = arr[i + 1];
        arr[i + 1] = arr[right];
        arr[right] = temp;

        System.out.println("Sau khi đặt pivot: " + Arrays.toString(arr));
        return i + 1; // vị trí pivot cuối cùng
    }

    public static void main(String[] args) {
//        int[] arr1 = randomArray(4);
//        int[] arr2 = arr1.clone();
//        System.out.println("Sorting 10,000 random integers...");
////        System.out.println(Arrays.toString(arr1));
//        long start1 = System.nanoTime();
//        MergeSort.sortArrayInt(arr1, 0, arr1.length - 1);
//        long end1 = System.nanoTime();
//
//        long start2 = System.nanoTime();
//        quickSort(arr2, 0, arr2.length - 1);
//        long end2 = System.nanoTime();
////        System.out.println(Arrays.toString(arr2));
//        System.out.println("Merge Sort time: " + (end1 - start1) / 1_000_000.0 + " ms");
//        System.out.println("Quick Sort time: " + (end2 - start2) / 1_000_000.0 + " ms");

        int[] arr = {6, 10, 2, 7, 8, 6, 5, 3, 1, 9, 7, 8};
        System.out.println("Mảng ban đầu: " + Arrays.toString(arr));
        quickSort(arr, 0, arr.length - 1);
        System.out.println("Mảng sau khi sắp xếp: " + Arrays.toString(arr));
    }

    private static int[] randomArray(int size) {
        int[] arr = new int[size];
        Random rand = new java.util.Random();
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(10);
        }
        return arr;
    }
}
