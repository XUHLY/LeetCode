package com.leyoung.algorithm.leetcode;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L11 {

    /**
     * 暴力超时
     */
    public int maxArea1(int[] height) {
        int len = height.length;
        int result = 0;
        int minHeight;
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                minHeight = Math.min(height[i], height[j]);
                result = Math.max(result, Math.abs(j- i) * minHeight);
            }
        }
        return result;
    }


    public int maxArea(int[] height) {
        int len = height.length;
        int left = 0;
        int right = len - 1;
        int result = 0;
        while (left <= right) {
            result = Math.max(result,(right - left) * Math.min(height[left],height[right]));
            if (height[left] < height[right]) {
                left ++;
            }else {
                right --;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        L11 l20 = new L11();
        System.out.println(l20.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
    }
}
