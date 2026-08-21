package com.leyoung.algorithm.leetcode;

import java.util.Arrays;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/21
 */
public class L53 {

    /**
     * 暴力超时
     *
     * @param nums
     * @return
     */
    public int maxSubArray1(int[] nums) {
        int len = nums.length;
        int result = Integer.MIN_VALUE;
        int curr;
        for (int i = 0; i < len; i++) {
            curr = 0;
            for (int j = i; j < len; j++) {
                curr += nums[j];
                result = Math.max(result, curr);
            }
        }
        return result;
    }


    /**
     * 动态规划
     * dp[i] = Math.max(dp[i-1] + num[i], num[i]);
     */
    public int maxSubArray(int[] nums) {
        int result = nums[0];
        int pre = 0;
        for (int num : nums) {
            // 思想是，走过的连续区间和与当前数取最大值
            // 这样整个dp数组中的最大值就是某连续最大值片段
            pre = Math.max(pre + num, num);
            result = Math.max(result, pre);
        }
        return result;
    }

    public static void main(String[] args) {
        L53 sol = new L53();
        System.out.println(sol.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        System.out.println(sol.maxSubArray(new int[]{-1}));
        System.out.println(sol.maxSubArray(new int[]{5, 4, -1, 7, 8}));
    }
}
