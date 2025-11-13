package com.thang.draft;

import com.thang.LinearSearch;
import com.thang.MergeSort;

import java.util.Random;

public class SearchAlgorithms {
    public static void main(String[] args) {
        int[] arr = randomArray(1000000); // 1 million elements
        int target = arr[new Random().nextInt(arr.length)]; // choose a random target from the array

        // Linear Search
        long start1 = System.nanoTime();
        int index1 = LinearSearch.search(arr, target);
        long end1 = System.nanoTime();

        System.out.println("Linear Search found " + target + " at index " + index1 +
                " in " + (end1 - start1) / 1_000_000.0 + " ms");

        // to use Binary Search: need an sorted array
        MergeSort.sortArrayInt(arr, 0, arr.length - 1);

        long start2 = System.nanoTime();
        int index2 = BinarySearch.search(arr, target);
        long end2 = System.nanoTime();

        System.out.println("Binary Search found " + target + " at index " + index2 +
                " in " + (end2 - start2) / 1_000_000.0 + " ms");
    }

    private static int[] randomArray(int size) {
        int[] arr = new int[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(1_000_000);
        }
        return arr;
    }
}
