package com.leyoung.algorithm.hot100;

import java.util.HashMap;
import java.util.Map;

class L10_560 {


    /**
     * 暴力能过
     */
    public int subarraySum1(int[] nums, int k) {
        int result = 0;
        int len = nums.length;
        int tmp;
        for (int i = 0; i < len; i++) {
            tmp = 0;
            for (int j = i; j < len; j++) {
                tmp += nums[j];
                if (tmp == k) {
                    result++;
                }
            }
        }
        return result;
    }

    /**
     * 前缀和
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
        L10_560 sol = new L10_560();
        System.out.println(sol.subarraySum(new int[]{1, 1, 1}, 2)); // 2
        System.out.println(sol.subarraySum(new int[]{1, 2, 3}, 3)); // 3
    }
}