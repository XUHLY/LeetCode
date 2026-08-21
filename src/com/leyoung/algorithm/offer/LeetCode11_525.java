package com.leyoung.algorithm.offer;

import java.util.HashMap;
import java.util.Map;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode11_525 {
    public int findMaxLength(int[] nums) {

        // 记录的是前缀和  某值 第一次出现的下标
        // 计算前缀和时
        Map<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int maxLen = 0;
        int pre = 0;
        for (int i = 0; i < nums.length; i++) {
            pre += nums[i] == 0 ? -1 : 1;

            if (!map.containsKey(pre)) {
                // 记录某和值第一次出现的数组下标
                map.put(pre, i);
            } else {
                // 当前 和下标 与 第一次出现的下标，中间的就是 0 1 数量相等的子数组，与已知长度取最大值
                maxLen = Math.max(maxLen, i - map.get(pre));
            }

        }
        return maxLen;
    }

    public static void main(String[] args) {
        LeetCode11_525 sol = new LeetCode11_525();
        System.out.println(sol.findMaxLength(new int[]{0, 1})); // 2
        System.out.println(sol.findMaxLength(new int[]{0, 1, 0})); // 3
    }
}
