package com.thang.draft;

import java.util.Arrays;

public class Maximum {
    public static int maxDistinctElements(int[] nums, int k) {
        //[nums[i] - k, nums[i] + k]
        //tìm ra khoảng này của mỗi phần tử ví dụ :
        //nums[0] = 1, k = 2 -> [1 - 2, 1 + 2] -> [-1, 3]
        //greedy kĩ thuật tham lam -> tìm ra khoảng left vs right của phần tử
        //cho candidate để tìm ra kẻ tham lam nếu có thì
        // tìm max giữa current (giả định nó là -infinity vì nhỏ nhất) và left
        //sau đó left chắc chắn đc gán vô current lúc này check xem nó có bé hơn right ko?
        //bé hơn gán current = candidate;
        //để current lúc này đc gán cái bé nhất trong khoảng left và right

        Arrays.sort(nums);
        int current = -999999999;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int left = nums[i] - k;
            int right = nums[i] + k;

            int candidate = Math.max(current + 1, left);
            if (candidate <= right) {
                count+=1;
                current = candidate;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        maxDistinctElements(new int[]{1, 3, 4, 2, 1}, 2);
    }
}
