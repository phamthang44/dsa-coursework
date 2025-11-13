package com.thang;

import com.thang.draft.SingleLinkedListCustom;

import java.util.LinkedList;

public class LinearSearch {

    // Tìm kiếm tuyến tính: duyệt lần lượt từng phần tử
    public static int search(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; // Trả về vị trí nếu tìm thấy
            }
        }
        return -1; // Không tìm thấy
    }

    public static Object search(LinkedList arr, Object target) {
        for (Object item : arr) {
            if (item.equals(target)) {
                return item;
            }
        }
        return null;
    }



    public static void main(String[] args) {
        LinkedList<Integer> arr = new LinkedList<>();
        int[] arr2 = new int[10000000];
        for (int i = 0; i < 10000000; i++) {
//            Integer randomInt = (int)(Math.random() * 10000);
            arr.add(i);
        }
        long start = System.currentTimeMillis();
        Integer result = (Integer) search(arr, -1);
        System.out.println("Found: " + result);
        long end = System.currentTimeMillis();
        System.out.println("Time taken: " + (end - start) + " ms");

        for (int i = 0; i < 10000000; i++) {
            arr2[i] = i;
        }

        long start2 = System.currentTimeMillis();
        int result2 = search(arr2, -1);
        System.out.println("Found: " + result2);
        long end2 = System.currentTimeMillis();
        System.out.println("Time taken: " + (end2 - start2) + " ms");

    }

}