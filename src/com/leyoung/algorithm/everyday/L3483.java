package com.leyoung.algorithm.everyday;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author huangliyang
 * @description
 * @date 2026/9/11
 */
public class L3483 {

    List<Integer> result = new ArrayList<>();
    List<Integer> visitedList = new ArrayList<>();

    /**
     * 回溯 + 剪枝
     * 全排列 + 剪枝
     */
    public int totalNumbers(int[] digits) {
        result.clear();
        backTrack(digits, new ArrayList<>());
        return result.size();
    }


    private void backTrack(int[] digits, List<Integer> path) {
        if (path.size() == 3) {
            Integer first = path.get(0);
            int currNum = path.get(0) * 100 + path.get(1) * 10 + path.get(2);

            if (first != 0 && (currNum & 1) == 0 && !result.contains(currNum)) {
                // 首位不为0 且为偶数
                result.add(currNum);
            }
            return;
        }


        for (int i = 0; i < digits.length; i++) {
            if (visitedList.contains(i)) {
                continue;
            }
            int digit = digits[i];

            path.add(digit);
            visitedList.add(i);
            backTrack(digits, path);
            visitedList.remove(visitedList.size() - 1);
            path.remove(path.size() - 1);
        }

    }


    /*
     * 题意转化：枚举三个互不相同的下标，过滤首位为 0 或末位为奇数的组合，并对数值去重。
     * 关键逻辑：不同下标组合可能组成同一个三位数，集合按数值保存正好消除这种重复。
     * 相似题目：0949（给定数字能组成的最大时间）
     */
    public int totalNumbers2(int[] digits) {
        // 核心不变量：
        // numbers 保存已枚举下标三元组能形成的所有不同合法三位偶数。
        // i、j、k 两两不同保证每个数字只使用输入数组中的一个实际位置一次。
        // 首位非零和末位为偶数正是三位偶数的完整定义，因此集合大小就是答案。
        // 三重循环覆盖全部有序位置选择，集合去重后不会因不同选择顺序重复计数。
        Set<Integer> numbers = new HashSet<>();
        for (int i = 0; i < digits.length; i++) {
            if (digits[i] == 0) {
                continue;
            }
            for (int j = 0; j < digits.length; j++) {
                if (j == i) {
                    continue;
                }
                for (int k = 0; k < digits.length; k++) {
                    if (k != i && k != j && (digits[k] & 1) == 0) {
                        numbers.add(digits[i] * 100 + digits[j] * 10 + digits[k]);
                    }
                }
            }
        }
        return numbers.size();
    }


    public static void main(String[] args) {
        L3483 sol = new L3483();
        System.out.println(sol.totalNumbers(new int[]{1, 2, 3, 4})); // 12
        System.out.println(sol.totalNumbers(new int[]{0, 2, 2})); // 2
        System.out.println(sol.totalNumbers(new int[]{6, 6, 6})); // 1
        System.out.println(sol.totalNumbers(new int[]{1, 3, 5})); // 0

        System.out.println(sol.totalNumbers2(new int[]{1, 2, 3, 4})); // 12
        System.out.println(sol.totalNumbers2(new int[]{0, 2, 2})); // 2
        System.out.println(sol.totalNumbers2(new int[]{6, 6, 6})); // 1
        System.out.println(sol.totalNumbers2(new int[]{1, 3, 5})); // 0
    }

}
