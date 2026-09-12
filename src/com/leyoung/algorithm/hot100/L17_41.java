package com.leyoung.algorithm.hot100;

import java.util.Arrays;

class L17_41 {

    /**
     * 排序 + O（n）查找   AC
     */
    public int firstMissingPositive(int[] nums) {

        Arrays.sort(nums);
        int len = nums.length;

        int pre = 0;
        for (int i = 0; i < len; i++) {
            if (nums[i] <= 0) {
                continue;
            }

            if (nums[i] - pre > 1) {
                return pre + 1;
            }
            pre = nums[i];
        }
        return nums[len - 1] <= 0 ? 1 : nums[len - 1] + 1;
    }

    /**
     * 官解
     */
    public int firstMissingPositive2(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            if (nums[i] <= 0) {
                nums[i] = n + 1;
            }
        }
        for (int i = 0; i < n; ++i) {
            int num = Math.abs(nums[i]);
            if (num <= n) {
                nums[num - 1] = -Math.abs(nums[num - 1]);
            }
        }
        for (int i = 0; i < n; ++i) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }
        return n + 1;
    }

    public static void main(String[] args) {
        L17_41 sol = new L17_41();
        System.out.println(sol.firstMissingPositive(new int[]{1, 2, 0}));  // 3
        System.out.println(sol.firstMissingPositive(new int[]{3, 4, -1, 1})); // 2
        System.out.println(sol.firstMissingPositive(new int[]{7, 8, 9, 11, 12})); // 1
    }
}