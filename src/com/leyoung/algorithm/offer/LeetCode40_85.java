package com.leyoung.algorithm.offer;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode40_85 {

    /**
     * dp构造直方图
     * 单调栈求最大面积
     */
    public int maximalRectangle(String[] matrix) {
        int row = matrix.length;
        if (row == 0) {
            return 0;
        }

        int col = matrix[0].length();

        // 构造每行 能向上连续延伸的1的个数，实际上就是构造39题中的直方图，对每行按39题直方图求最大面积，全部比较即可得出最大值
        int[][] dp = new int[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (matrix[i].charAt(j) == '1') {
                    // 若当前行 当前列为1 则使用dp公式
                    // 当前列  之前的数据加上 当前1  就是 当前列能向上连续延伸1的个数
                    dp[i][j] = (i == 0 ? 0 : dp[i - 1][j]) + 1;
                }
            }
        }

        // 使用39题的单调栈解法求每行直方图连续最大面积
        int max = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int r = 0; r < row; r++) {
            int[] heights = dp[r];
            int len = heights.length;
            int[] lefts = new int[len];
            int[] rights = new int[len];
            Arrays.fill(rights, len);

            for (int j = 0; j < len; ++j) {
                // 比当前大的都弹出
                while (!stack.isEmpty() && heights[j] <= heights[stack.peek()]) {
                    Integer leftHigherIndex = stack.pop();
                    // 当前i位置高度  比单调栈弹出的都矮，则当前位置是单调栈弹出元素右边第一个矮的
                    rights[leftHigherIndex] = j;
                }
                // 要找的就是左边第一个比自己小（矮）的下标，栈为空，说明左边的都比自己高，设置成 - 1
                lefts[j] = stack.isEmpty() ? -1 : stack.peek();
                stack.push(j);
            }

            for (int j = 0; j < heights.length; j++) {
                max = Math.max(max, heights[j] * (rights[j] - lefts[j] - 1));
            }

            stack.clear();
        }

        return max;
    }


    /**
     * dp构造直方图
     * 双指针最大面积
     */
    public int maximalRectangle2(String[] matrix) {
        int row = matrix.length;
        if (row == 0) {
            return 0;
        }

        int col = matrix[0].length();

        // 构造每行 能向上连续延伸的1的个数，实际上就是构造39题中的直方图，对每行按39题直方图求最大面积，全部比较即可得出最大值
        int[][] dp = new int[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (matrix[i].charAt(j) == '1') {
                    // 若当前行 当前列为1 则使用dp公式
                    // 当前列  之前的数据加上 当前1  就是 当前列能向上连续延伸1的个数
                    dp[i][j] = (i == 0 ? 0 : dp[i - 1][j]) + 1;
                }
            }
        }

        // 使用39题的单调栈解法求每行直方图连续最大面积
        int max = 0;
        for (int r = 0; r < row; r++) {
            int[] heights = dp[r];
            int len = heights.length;
            int left, right;
            int currMax = 0;
            for (int i = 0; i < len; i++) {
                left = i;
                right = i;

                if (heights[i] * len > currMax) {
                    // 向左延伸到第一个比他矮的位置，直到-1
                    while (left >= 0 && heights[i] <= heights[left]) {
                        left--;
                    }

                    // 向右延伸到第一个比他矮的位置，直到 len
                    while (right < len && heights[i] <= heights[right]) {
                        right++;
                    }

                    currMax = Math.max(currMax, (right - left - 1) * heights[i]);
                }
                max = Math.max(max, currMax);
            }

        }

        return max;
    }

    public static void main(String[] args) {
        LeetCode40_85 sol = new LeetCode40_85();

        System.out.println(sol.maximalRectangle(new String[]{"10100", "10111", "11111", "10010"}));
        System.out.println(sol.maximalRectangle2(new String[]{"10100", "10111", "11111", "10010"}));
    }
}
