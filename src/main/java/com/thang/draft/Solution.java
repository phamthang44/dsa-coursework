package com.thang.draft;

import java.util.*;

public class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        HashSet<Integer> numsList1 = new HashSet<>();
        HashSet<Integer> numsList2 = new HashSet<>();
        for (int num : nums1) {
            numsList1.add(num);
        }
        for (int num : nums2) {
            numsList2.add(num);
        }

        numsList1.retainAll(numsList2);

        HashSet<Integer> set1 = new HashSet<>(numsList1);
        int[] result = new int[set1.size()];
        return set1.stream().mapToInt(Integer::intValue).toArray();
    }

    public int[] intersection2(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return intersection(nums2, nums1);
        }

        Set<Integer> set = new HashSet<>();
        for (int num : nums1) {
            set.add(num);
        }

        Set<Integer> resultSet = new HashSet<>();
        for (int num : nums2) {
            if (set.contains(num)) {
                resultSet.add(num);
            }
        }

        // Chuyển kết quả về mảng
        int[] result = new int[resultSet.size()];
        int i = 0;
        for (int num : resultSet) {
            result[i++] = num;
        }
        return result;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};
        int[] result = solution.intersection2(nums1, nums2);
        System.out.println(Arrays.toString(result));
    }
}
