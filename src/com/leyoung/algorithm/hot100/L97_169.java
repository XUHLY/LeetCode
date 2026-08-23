package com.leyoung.algorithm.hot100;

import java.util.HashMap;
import java.util.Map;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L97_169 {

    public int majorityElement(int[] nums) {
        Map<Integer, Integer> exist = new HashMap<>();
        for (int num : nums) {
            exist.put(num, exist.getOrDefault(num, 0) + 1);
        }

        for (int num : nums) {
            if (exist.get(num) > (nums.length >> 1)) {
                return num;
            }
        }

        return 0;
    }


    public int majorityElement2(int[] nums) {
        int vote = 0;
        int res = nums[0];
        // 一命抵一命，人数最多的那个肯定活到最后
        for (int num : nums) {
            if (res == num) {
                vote++;
            } else {
                vote--;
                if (vote == 0) {
                    res = num;
                    vote++;
                }
            }
        }
        return res;
    }
    public static void main(String[] args) {
        L97_169 sol = new L97_169();
        System.out.println(sol.majorityElement(new int[]{3,2,3}));
        System.out.println(sol.majorityElement2(new int[]{3,2,3}));
    }
}
