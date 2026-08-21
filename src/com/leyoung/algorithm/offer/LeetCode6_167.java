package com.leyoung.algorithm.offer;

import java.util.Arrays;

/**
 * 给定一个已按照 升序排列  的整数数组 numbers ，请你从数组中找出两个数满足相加之和等于目标数 target 。
 * <p>
 * 函数应该以长度为 2 的整数数组的形式返回这两个数的下标值。numbers 的下标 从 0 开始计数 ，所以答案数组应当满足 0 <= answer[0] < answer[1] < numbers.length 。
 * <p>
 * 假设数组中存在且只存在一对符合条件的数字，同时一个数字不能使用两次。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：numbers = [1,2,4,6,10], target = 8
 * 输出：[1,3]
 * 解释：2 与 6 之和等于目标数 8 。因此 index1 = 1, index2 = 3 。
 * 示例 2：
 * <p>
 * 输入：numbers = [2,3,4], target = 6
 * 输出：[0,2]
 * 示例 3：
 * <p>
 * 输入：numbers = [-1,0], target = -1
 * 输出：[0,1]
 * <p>
 * <p>
 * 提示：
 * <p>
 * 2 <= numbers.length <= 3 * 104
 * -1000 <= numbers[i] <= 1000
 * numbers 按 非递减顺序 排列
 * -1000 <= target <= 1000
 * 仅存在一个有效答案
 *
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode6_167 {

    /**
     *
     * @param numbers
     * @param target
     * @return
     */
    public int[] twoSum2(int[] numbers, int target) {
        // 左指针指向头部最小值
        int left = 0;
        // 右指针指向尾部最大值
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                // 找到唯一解，返回下标
                return new int[]{left, right};
            } else if (sum < target) {
                // 和偏小，左指针右移，尝试增大和
                left++;
            } else {
                // 和偏大，右指针左移，尝试减小和
                right--;
            }
        }
        // 题目保证一定存在一组解，代码不会走到这里
        return new int[]{-1, -1};
    }

    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length -1;
        int[] result = new int[2];

        while (left < right) {
            int leftVal = numbers[left];
            int rightVal = numbers[right];

            if (rightVal + leftVal == target) {
                result[0] = left;
                result[1] = right;
                return result;
            }

            if (leftVal + rightVal > target) {
                right --;
            }else {
                left ++;
            }
        }

        return result;
    }


    public static void main(String[] args) {
        LeetCode6_167 sol = new LeetCode6_167();
        System.out.println(Arrays.toString(sol.twoSum(new int[]{1, 2, 4, 6, 10}, 8))); // [1,3]
        System.out.println(Arrays.toString(sol.twoSum(new int[]{2, 3, 4}, 6))); //[0,2]
        System.out.println(Arrays.toString(sol.twoSum(new int[]{-1, 0}, -1))); //[0,1]
    }
}
