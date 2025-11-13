package com.thang.draft;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class Test {
    public static void main(String[] args) {
        Queue queue = new ArrayDeque();
//        String s = ",; W;:GlG:;l ;,";
//        String validString = s.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
//        int left = 0;
//        int right = validString.length() - 1;
//        boolean flag = false;
//        System.out.println(validString);
//        String[] arrString = validString.split("");
//        if (s.equals(" ")) {
//            flag = true;
//            System.out.println(flag);
//            return;
//        }
//         while (left < right) {
//             if (arrString[left].equals(arrString[right])) {
//                 flag = true;
//             } else {
//                 flag = false;
//             }
//             left++;
//             right--;
//         }
//        System.out.println(flag);
//        System.out.println(factorial(25L));
//        System.out.println("recursive: ");

//        System.out.println();
//        System.out.println("non-recursive: ");
//
//        for (int x = 3; x < 50; x++) {
//            System.out.print(fib2(x) + " ");
//        }
//        System.out.println();
//        for (int x = 0; x < 50; x++) {
//            System.out.print(fib(x) + " ");
//        }

//        System.out.println(printFlag(5));
//        printPattern(5);
//        System.out.println(printPatternV2(5));
//        sortCustom(new int[]{1, 5, 3, 7, 2, 8, 4, 11, 23, 6, 9, 0, 36, 63, 18, 81});
//        selectionSortV2(new int[]{1, 5, 3, 7, 2, 8, 4, 11, 11, 11, 9, 0, 11, 36, 18, 81});
//        System.out.println("Bubble sort v1");
//        bubbleSortV1();
//        int[] numbers = {1, 3, 4, 2, 5, 6, 0, 36, 63, 18, 81};
//        bubbleSortV2(numbers);

    }

    public static long factorial(long n) {
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    public static int factorialV2(int n) {
        if (n == 0) return 1;
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static long fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    public static long fib2(long n) {
        long i = n + 1;
        long[] arr = new long[Math.toIntExact(i)];
        arr[0] = 0;
        arr[1] = 1;
        for (long j = 2; j < i; j++) {
            arr[Math.toIntExact(j)] = arr[Math.toIntExact(j - 1)] + arr[Math.toIntExact(j - 2)];
        }
        return arr[Math.toIntExact(n)];
    }
    
//    public static void printPattern(int n) {
//        if (n > 0) {
//            printFlag(n, "#");
//            printPattern(n - 1);
//            printFlag(n, "*");
//
//        }
//
//    }
//    public static void printFlag(int n, String ch) {
//        for (int i = 0; i < n; i++) {
//            System.out.print(" " + ch);
//        }
//        System.out.println();
//    }
    public static void printPattern(int n) {
        if (n > 0) {

            printPattern(n - 1);
            printFlag(n, "*");

        }
    }

    public static void printFlag(int n, String ch) {
        for (int i = 0; i < n; i++) {
            System.out.print(ch + " ");
        }
        System.out.println();
    }

    public static void sortCustom(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < nums[i]) {
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(nums));
    }

    public static void bubbleSortV2(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j] > arr[j + 1]) {
                    // swap temp and arr[i]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
        System.out.println("Bubble sort v2");
        System.out.println(Arrays.toString(arr));
    }

    public static void bubbleSortV1() {
        int[] numbers = {1, 3, 4, 2, 5, 6, 0, 36, 63, 18, 81};
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length - 1; j++) {
                if (numbers[i] > numbers[j]) {
                    int tempNumber = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = tempNumber;
                }
            }
        }
        System.out.println(Arrays.toString(numbers));
    }

    public static void selectionSortV2(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[minIndex] > nums[j]) {
                    minIndex = j;
                }
            }

            int temp = nums[i];
            nums[i] = nums[minIndex];
            nums[minIndex] = temp;

        }
        System.out.println(Arrays.toString(nums));
    }


//    public static String printPatternV2(int n) {
//        StringBuilder sb = new StringBuilder();
//        if (n > 0) {
//            printFlag(n, "*");
//            printPattern(n - 1);
//            printFlag(n, "#");
//
//        }
//        return sb.toString();
//    }

}
