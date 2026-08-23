package com.leyoung.algorithm.hot100;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L5_11 {
    public int maxArea(int[] height) {
        int len = height.length;

        int left = 0;
        int right = len - 1;
        int maxResult = 0;

        while (left < right) {

            maxResult = Math.max(maxResult, Math.min(height[left], height[right]) * (right - left));

            // 水桶在越来越窄的情况下只有换短板才有可能通过增加高度从而增加盛水量。
            if (height[left] <= height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxResult;
    }

    public static void main(String[] args) {
        L5_11 sol = new L5_11();
        int[] ints = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(sol.maxArea(ints));
    }
}
