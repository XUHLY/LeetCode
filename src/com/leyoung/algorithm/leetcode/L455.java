package com.leyoung.algorithm.leetcode;

import java.util.Arrays;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L455 {

    /**
     * 排序 + 贪心  + 双指针
     * <p>
     * 为了尽可能满足最多数量的孩子，从贪心的角度考虑，
     * 应该按照孩子的胃口从小到大的顺序依次满足每个孩子，且对于每个孩子，
     * 应该选择可以满足这个孩子的胃口且尺寸最小的饼干。
     */
    public int findContentChildren(int[] g, int[] s) {

        int result = 0;

        Arrays.sort(g);
        Arrays.sort(s);

        int gLen = g.length;
        int sLen = s.length;

        for (int i = 0, j = 0; i < gLen && j < sLen; i++, j++) {

            while (j < sLen && g[i] > s[j]) {
                j++;
            }

            if (j < sLen) {
                result++;
            }

        }
        return result;
    }


    /**
     * 排序 + 贪心  + 双指针
     * <p>
     * 为了尽可能满足最多数量的孩子，从贪心的角度考虑，
     * 应该按照孩子的胃口从小到大的顺序依次满足每个孩子，且对于每个孩子，
     * 应该选择可以满足这个孩子的胃口且尺寸最小的饼干。
     */
    public int findContentChildren2(int[] g, int[] s) {

        Arrays.sort(g);
        Arrays.sort(s);

        int gLen = g.length;
        int sLen = s.length;

        int i = 0, j = 0;
        while (i < gLen && j < sLen) {
            if (g[i] <= s[j]) {
                i++;
            }
            j++;
        }
        return i;
    }

    public static void main(String[] args) {
        L455 l547 = new L455();
        System.out.println(l547.findContentChildren(new int[]{1, 2, 3}, new int[]{1, 1}));
        System.out.println(l547.findContentChildren2(new int[]{1, 2, 3}, new int[]{1, 1}));
    }
}
