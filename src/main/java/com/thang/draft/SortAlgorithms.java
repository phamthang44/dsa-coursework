package com.thang.draft;

import com.thang.MergeSort;

import java.util.Arrays;

public class SortAlgorithms {

    public static void main(String[] args) {
        int[] arr1 = randomArray(10);
        int[] arr2 = arr1.clone();
        System.out.println("Sorting 10,000 random integers...");
        System.out.println(Arrays.toString(arr1));
        long start1 = System.nanoTime();
        SelectionSort.sort(arr1);
        long end1 = System.nanoTime();

        long start2 = System.nanoTime();
        MergeSort.sortArrayInt(arr2, 0, arr2.length - 1);
        long end2 = System.nanoTime();
        System.out.println(Arrays.toString(arr2));
        System.out.println("Selection Sort time: " + (end1 - start1) / 1_000_000.0 + " ms");
        System.out.println("Merge Sort time: " + (end2 - start2) / 1_000_000.0 + " ms");

    }

    private static int[] randomArray(int size) {
        int[] arr = new int[size];
        java.util.Random rand = new java.util.Random();
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(1000);
        }
        return arr;
    }


}
