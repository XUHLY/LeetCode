package com.leyoung.algorithm.offer;

import java.util.HashMap;
import java.util.Map;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode10_560 {


    /**
     * 错误  原题可以包含小数
     * 滑动窗口不适用
     *
     * @param nums
     * @param k
     * @return
     */
    public int subarraySum1(int[] nums, int k) {
        int l = 0, r = 0;
        int len = nums.length;
        int sum = 0;

        int count = 0;

        while (r < len) {
            sum += nums[r];

            while (sum > k && l < r) {
                sum -= nums[l];
                l++;
            }

            if (sum == k) count++;

            r++;
        }

        return count;
    }


    /**
     * 前缀和 + 哈希表
     * @param nums
     * @param k
     * @return
     */
    public int subarraySum(int[] nums, int k) {
        // 记录前缀和某值出现的次数
        Map<Integer, Integer> map = new HashMap<>();
        // 初始0出现一次，也是前缀和 preSum[0] = 0  的体现，这里为了防止，第一个num就是k
        map.put(0, 1);

        int preSum = 0;
        int count = 0;
        for (int num : nums) {
            preSum += num;
            // 重点：因为 map记录了 某和 值出现的次数，不管数组中是否有 0 负数，都可以准确体现
            // 当前前缀和 - k 获取的 之前某和出现的次数  就是 连续数组和为k 的次数
            count += map.getOrDefault(preSum - k, 0);
            // 记录前缀和某值次数
            map.put(preSum, map.getOrDefault(preSum, 0) + 1);
        }

        return count;

    }

    public static void main(String[] args) {
        LeetCode10_560 sol = new LeetCode10_560();
        System.out.println(sol.subarraySum(new int[]{1, 1, 1}, 2)); // 2
        System.out.println(sol.subarraySum(new int[]{1, 2, 3}, 3)); // 3
    }
}
