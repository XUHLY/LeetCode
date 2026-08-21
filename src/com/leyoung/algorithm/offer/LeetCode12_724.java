package com.leyoung.algorithm.offer;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode12_724 {

    public int pivotIndex(int[] nums) {
        int result = -1;

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        int preSum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (2 * preSum + nums[i] == sum) {
                return i;
            }

            preSum += nums[i];
        }


        return result;

    }

    public static void main(String[] args) {
        LeetCode12_724 sol = new LeetCode12_724();
        System.out.println(sol.pivotIndex(new int[]{1, 7, 3, 6, 5, 6})); // 3
        System.out.println(sol.pivotIndex(new int[]{1, 2, 3})); // -1
        System.out.println(sol.pivotIndex(new int[]{2, 1, -1})); // 0
    }
}
