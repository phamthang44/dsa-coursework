package com.thang.draft;

public class BinarySearch {

    // Tìm kiếm nhị phân: yêu cầu mảng ĐÃ SẮP XẾP
    public static int search(int[] arr, int target) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid; // Tìm thấy phần tử
            }
            if (arr[mid] < target) {
                left = mid + 1; // Bỏ nửa bên trái
            } else {
                right = mid - 1; // Bỏ nửa bên phải
            }
        }
        return -1; // Không tìm thấy
    }

    public static int binarySearch(int[] arr, int target, int left, int right, int mid) {
        if (left > right) {
            return -1; // Không tìm thấy
        }

        mid = left + (right - left) / 2;

        if (arr[mid] == target) {
            return mid; // Tìm thấy phần tử
        }
        if (arr[mid] < target) {
            return binarySearch(arr, target, mid + 1, right, mid); // Tìm nửa bên phải
        } else {
            return binarySearch(arr, target, left, mid - 1, mid); // Tìm nửa bên trái
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15};
        int target = 7;
        long start = System.currentTimeMillis();
        int result = search(arr, target);
        System.out.println("Found at index: " + result);
        long end = System.currentTimeMillis();
        System.out.println("Time taken: " + (end - start) + " ms");
        // Test đệ quy

        long start1 = System.currentTimeMillis();
        int resultRec = binarySearch(arr, target, 0, arr.length - 1, 0);
        System.out.println("Found at index (recursive): " + resultRec);
        long end1 = System.currentTimeMillis();
        System.out.println("Time taken (recursive): " + (end1 - start1) + " ms");


    }
}