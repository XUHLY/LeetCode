package com.leyoung.algorithm.real;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * 题目内容
 * 在一个消除游戏中，一排不同能量值的能量球静止在网格中。当触发消除机制时，相邻能量球会发生碰撞。
 * 如果两个能量球能量值不同，能量值较低的球会被能量值较高的球吞噬并消除。
 * 如果两个能量球能量值完全相同，它们会同归于尽并同时消除。
 * 给定初始能量球序列，请模拟消除过程，找出最终留在场上的能量球序列。
 * 约束：能量球个数不超过 1000，能量值为非负整数且不超过 10000。
 * <p>
 * 输入描述
 * 第一行输入整数 n，表示能量球数量。
 * 第二行输入 n 个能量值，用英文逗号分隔。
 * 输出描述
 * 输出最终留在场上的能量球序列，用英文逗号分隔；如果没有能量球留存，则输出空内容。
 * <p>
 * 样例 1
 * 输入：
 * 5
 * 3,5,5,2,3
 * 输出：
 * 3
 * 说明：
 * 3 被 5 吞噬，两个 5 同归于尽；随后 2 被 3 吞噬，最终剩下 3。
 * 样例 2
 * 输入：
 * 6
 * 1,2,2,1,3,4
 * 输出：
 * 4
 * 说明：
 * 1 被 2 吞噬，两个 2 同归于尽；后续 1 被 3 吞噬，3 又被 4 吞噬，最终剩下 4。
 *
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class Real606 {

    int[] de(int[] bals) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.push(bals[0]);
        for (int i = 1; i < bals.length; i++) {
            int currBal = bals[i];

            while (!deque.isEmpty()) {
                Integer top = deque.peek();
                if (top == currBal) {
                    currBal = -1;
                    deque.pop();
                    break;
                }

                if (top > currBal) {
                    currBal = -1;
                    break;
                } else {
                    deque.pop();
                }
            }

            if (currBal != - 1) {
                deque.push(currBal);
            }
        }

        Object[] array = deque.toArray();

        int[] array1 = deque.stream().mapToInt(Integer::new).toArray();

        return array1;
    }

    public static void main(String[] args) {
        Real606 sol = new Real606();
        System.out.println(Arrays.toString(sol.de(new int[]{3, 5, 5, 2, 3}))); //[3]
        System.out.println(Arrays.toString(sol.de(new int[]{1,2,2,1,3,4}))); // [4]
    }
}
