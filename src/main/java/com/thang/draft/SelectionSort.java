package com.thang.draft;

import java.util.LinkedList;
import java.util.List;

public class SelectionSort {

    public static void sort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // Hoán đổi phần tử nhỏ nhất với phần tử đầu dãy chưa sắp xếp
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {
        sortLinkedList();
    }

    public static void sortLinkedList() {
        List<Integer> list = new LinkedList<>();

        for (int i = 5; i > 0; i--) {
            list.add(i);
        }

        System.out.println("Before sorting: " + list);

        // Selection Sort
        for (int i = 0; i < list.size() - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(j) < list.get(minIndex)) {
                    minIndex = j;
                }
            }

            // Swap phần tử ở i và minIndex
            if (minIndex != i) {
                int temp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }

        System.out.println("After sorting: " + list);
    }
}
