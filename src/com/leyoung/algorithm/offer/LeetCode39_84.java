package com.leyoung.algorithm.offer;

import java.util.ArrayDeque;
import java.util.Arrays;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode39_84 {

    /**
     * 暴力超时  横向遍历
     */
    public int largestRectangleArea1(int[] heights) {

        int max = 0;
        for (int i = 0; i < heights.length; i++) {
            int minHeight = Integer.MAX_VALUE;

            for (int j = i; j < heights.length; j++) {
                minHeight = Math.min(minHeight, heights[j]);
                max = Math.max(max, minHeight * (j + 1 - i));
            }
        }
        return max;
    }


    /**
     *
     */
    public int largestRectangleArea(int[] heights) {

        int max = 0;
        int left, right;
        // 以当前为基点，向两边扩展，找当前节点为高的最大面积
        for (int i = 0; i < heights.length; i++) {
            left = i - 1;
            right = i + 1;

            if (heights.length * heights[i] > max) {
                // 比当前节点高 大的才能扩大面积
                while (left >= 0 && heights[left] >= heights[i]) {
                    left--;
                }

                while (right <= heights.length - 1 && heights[right] >= heights[i]) {
                    right++;
                }

                max = Math.max(max, heights[i] * (right - left - 1));
            }

        }
        return max;
    }

    /**
     * 单调栈
     */
    public int largestRectangleArea2(int[] heights) {
        int len = heights.length;

        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int[] lefts = new int[len];
        int[] rights = new int[len];

        for (int i = 0; i < len; ++i) {
            // 比当前大的都弹出
            while (!stack.isEmpty() && heights[i] <= heights[stack.peek()]) {
                stack.pop();
            }
            // 要找的就是左边第一个比自己小（矮）的下标，栈为空，说明左边的都比自己高，设置成 - 1
            lefts[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();

        for (int i = len - 1; i >= 0; --i) {
            while (!stack.isEmpty() && heights[i] <= heights[stack.peek()]) {
                stack.pop();
            }
            // 要找的就是右边第一个比自己小（矮）的下标,栈为空，说明右边的都比自己高，设置成 len
            rights[i] = stack.isEmpty() ? len : stack.peek();
            stack.push(i);
        }

        int max = 0;
        for (int i = 0; i < len; i++) {
            max = Math.max(max, heights[i] * (rights[i] - lefts[i] - 1));
        }
        return max;
    }

    /**
     * 单调栈  常数优化
     */
    public int largestRectangleArea3(int[] heights) {
        int len = heights.length;

        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int[] lefts = new int[len];
        int[] rights = new int[len];

        // 填充长度
        Arrays.fill(rights,len);

        for (int i = 0; i < len; ++i) {
            // 比当前大的都弹出
            while (!stack.isEmpty() && heights[i] <= heights[stack.peek()]) {
                Integer leftHigherIndex = stack.pop();
                // 当前i位置高度  比单调栈弹出的都矮，则当前位置是单调栈弹出元素右边第一个矮的
                rights[leftHigherIndex] = i;
            }
            // 要找的就是左边第一个比自己小（矮）的下标，栈为空，说明左边的都比自己高，设置成 - 1
            lefts[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }


        int max = 0;
        for (int i = 0; i < len; i++) {
            max = Math.max(max, heights[i] * (rights[i] - lefts[i] - 1));
        }
        return max;
    }

    public static void main(String[] args) {
        LeetCode39_84 sol = new LeetCode39_84();
//        System.out.println(sol.largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3}));
//        System.out.println(sol.largestRectangleArea(new int[]{2, 4}));

//        System.out.println(sol.largestRectangleArea2(new int[]{2, 1, 5, 6, 2, 3}));
//        System.out.println(sol.largestRectangleArea2(new int[]{2, 4}));

        System.out.println(sol.largestRectangleArea3(new int[]{2, 1, 5, 6, 2, 3}));
        System.out.println(sol.largestRectangleArea3(new int[]{2, 4}));
    }
}
