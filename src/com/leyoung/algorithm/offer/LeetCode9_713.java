package com.leyoung.algorithm.offer;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode9_713 {

    public int numSubarrayProductLessThanK1(int[] nums, int k) {

        int count = 0;
        int right = 0;
        int left = 0;
        int mu = 1;
        while (right < nums.length) {
            mu *= nums[right];

            while (left <= right && mu >= k) {
                mu /= nums[left];
                left ++;
            }

            // 重点要理解这里
            count += (right - left + 1);

            right ++;
        }

        return count;
    }

    public int numSubarrayProductLessThanK(int[] nums, int k) {

        int count = 0;
        int right;

        for (int left = 0; left < nums.length; left++) {
            int mu = 1;
            right = left;

            while (right < nums.length && (mu *= nums[right]) < k ) {
                right++;
                count++;
            }
        }

        return count;
    }


    public static void main(String[] args) {
        LeetCode9_713 sol = new LeetCode9_713();
        System.out.println(sol.numSubarrayProductLessThanK(new int[]{10, 5, 2, 6}, 100)); // 8
        System.out.println(sol.numSubarrayProductLessThanK(new int[]{1,2,3}, 0)); // 8
        System.out.println(sol.numSubarrayProductLessThanK(new int[]{1, 1, 1}, 2)); // 8
    }
}
