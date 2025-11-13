package com.thang.draft;

public class BubbleSort {

    public static void sortBubble(int[] arr) {
//        int[] numbers = {1, 3, 4, 2, 5, 6};
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length - 1; j++) {
                if (arr[i] > arr[j]) {
                    int tempNumber = arr[i];
                    arr[i] = arr[j];
                    arr[j] = tempNumber;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] numbers = {1, 3, 4, 2, 5, 6, 0, 36, 63, 18, 81};
        sortBubble(numbers);
        System.out.println("After bubble sort:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
    }

}
