package com.leyoung.algorithm.hot100;

import java.util.HashMap;
import java.util.Map;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L96_136 {

    public int singleNumber(int[] nums) {
        int len = nums.length;
        if (len == 1) {
            return nums[0];
        }

        Map<Integer, Integer> exist = new HashMap<>();
        for (int num : nums) {
            exist.put(num, exist.getOrDefault(num, 0) + 1);
        }

        for (int num : nums) {
            if (exist.get(num) == 1) {
                return num;
            }
        }

        return 0;
    }


    /**
     * 异或操作  所有数字全部异或完成，剩下的就是单下的那个数字
     */
    public int singleNumber2(int[] nums) {
        int len = nums.length;
        if (len == 1) {
            return nums[0];
        }

        int ans = 0;

        for (int num : nums) {
            ans = ans ^ num;
        }

        return ans;
    }

    public static void main(String[] args) {
        L96_136 sol = new L96_136();
        System.out.println(sol.singleNumber(new int[]{2, 2, 1}));
        System.out.println(sol.singleNumber(new int[]{4, 1, 2, 1, 2}));
        System.out.println(sol.singleNumber(new int[]{1}));
    }
}
