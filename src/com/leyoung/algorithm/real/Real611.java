package com.leyoung.algorithm.real;

/**
 * 题目内容
 * 给定一个整数数组，请找出最长的子串，使得该子串中任意两个相邻元素的绝对差都严格大于 1。输出这个最长子串的长度。
 * 这里的子串指数组中的连续片段。数组长度 n 的范围为 0 到 1000，数组元素范围为 0 到 10000。
 * <p>
 * 输入描述
 * 输入为一个整数数组，元素之间用英文逗号分隔。若输入为空，则表示空数组。
 * 输出描述
 * 输出满足条件的最长子串长度。
 * <p>
 * 样例 1
 * 输入：
 * 1,3,4,5,6,5,4
 * 输出：
 * 2
 * 说明：
 * 最长子串是 1,3，长度为 2。
 * 样例 2
 * 输入：
 * 1,3,5,7
 * 输出：
 * 4
 * 说明：
 * 整个数组相邻元素绝对差都严格大于 1。
 *
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class Real611 {

    public int maxStr(int[] s) {

        int len = s.length;
        int max = 0;
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len; j++) {
                if (Math.abs(s[i] - s[j]) <= 1) {
                    max = Math.max(j - i + 1, max);
                    break;
                }
            }
        }

        return max == 0 ? len : max;
    }


    public int maxStr2(int[] s) {

        int len = s.length;
        int max = 0;

        int left = 0, right = 1;
        while (left < len && right < len) {
            if (Math.abs(s[right] - s[right - 1]) <= 1) {
                max = Math.max(max, right - left);
                left = right;
            }
            right++;
        }

        return max == 0 ? len : max;
    }

    public static void main(String[] args) {
        Real611 sol = new Real611();
        System.out.println(sol.maxStr(new int[]{1, 3, 4, 5, 6, 5, 4})); // 2
        System.out.println(sol.maxStr(new int[]{1, 3, 5, 7})); // 4
        System.out.println(sol.maxStr2(new int[]{1, 3, 4, 5, 6, 5, 4})); // 2
        System.out.println(sol.maxStr2(new int[]{1, 3, 5, 7})); // 4
    }
}
