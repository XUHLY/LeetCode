package com.leyoung.algorithm.hot100;

import java.util.Arrays;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L4_283 {
    public void moveZeroes(int[] nums) {

        int len = nums.length;

        int slow = 0;
        int tmp;
        for (int fast = 0; fast < len; fast++) {
            if (nums[fast] != 0) {
                tmp = nums[fast];
                nums[fast] = nums[slow];
                nums[slow] = tmp;
                slow ++;
            }
        }
    }

    public static void main(String[] args) {
        L4_283 l547 = new L4_283();
//        int[] ints = {0, 1, 0, 3, 12};
        int[] ints = {1};
        l547.moveZeroes(ints);
        System.out.println(Arrays.toString(ints));
    }
}
