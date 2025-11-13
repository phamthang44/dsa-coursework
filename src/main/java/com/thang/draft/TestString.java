package com.thang.draft;

import java.util.Arrays;

public class TestString {
    public static void main(String[] args) {
        System.out.println(isValid("()"));
    }
    public static boolean isValid(String s) {
        String[] arr = s.split("");
        boolean flag = true;
        System.out.println(Arrays.toString(arr));
        for (int i = 0; i < arr.length; i++) {
            String temp = arr[i];
            if (!temp.equals(arr[i])) {
                flag = false;
            }
            flag = true;
        }
        return flag;
    }
}
