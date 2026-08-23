package com.leyoung.algorithm.hot100;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * @author huangliyang
 * @description 1、两数之和
 * @date 2021/6/18
 */
public class L1_1 {

    public int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> exist = new HashMap<>();
        int[] result = new int[2];
        for (int i = 0; i < nums.length; i++) {
            if (exist.containsKey(target - nums[i])) {
                return new int[]{exist.get(target - nums[i]), i};
            }
            exist.put(nums[i], i);
        }
        return result;
    }


    public static void main(String[] args) {
        L1_1 sol = new L1_1();

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        System.out.println(Arrays.toString(sol.twoSum(nums, target)));
    }
}
