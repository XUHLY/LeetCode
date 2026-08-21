package com.leyoung.algorithm.offer;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode38_739 {


    /**
     * 超时
     *
     * @param temperatures
     * @return
     */
    public int[] dailyTemperatures(int[] temperatures) {

        int[] result = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            int days = 0;
            for (int j = i; j < temperatures.length; j++) {
                if (temperatures[j] > temperatures[i]) {
                    days = j - i;
                    break;
                }
            }
            result[i] = days;
        }
        return result;
    }


    /**
     *  单调栈
     *  栈中存之前温度的下标，再遍历到第一个比他温度大的时候根据下标去更新其步长
     *  更新其答案后，弹出其下标。这样栈中记录下标对应的温度都是递减的
     *
     *
     * @param temperatures
     * @return
     */
    public int[] dailyTemperatures2(int[] temperatures) {
        int length = temperatures.length;
        // 答案数组
        int[] result = new int[length];
        // 单调栈 栈低到栈顶温度降序  记录这些温度的下标
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < length; i++) {
            int temperature = temperatures[i];

            // 把比当前温度小的答案都在此循环中更新
            while (!stack.isEmpty()
                    && temperature > temperatures[stack.peek()]) {
                // 上一个比当前温度小的下标，去更新上一个温度的的
                Integer preIdx = stack.pop();
                result[preIdx] = i - preIdx;
            }
            // 当前温度下标入栈   因为比当前温度小的步长已经更新到结果数组
            // 且已弹出这些温度的下标，当前温度的答案 将在第一个比他大的温度时更新
            stack.push(i);
        }

        return result;
    }

    public static void main(String[] args) {
        LeetCode38_739 sol = new LeetCode38_739();
//        System.out.println(Arrays.toString(sol.dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73})));
        System.out.println(Arrays.toString(sol.dailyTemperatures2(new int[]{73, 74, 75, 71, 69, 72, 76, 73})));
    }
}
