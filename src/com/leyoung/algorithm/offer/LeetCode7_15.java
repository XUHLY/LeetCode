package com.leyoung.algorithm.offer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 给定一个包含 n 个整数的数组 nums，判断 nums 中是否存在三个元素 a ，b ，c ，使得 a + b + c = 0 ？请找出所有和为 0 且 不重复 的三元组。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：nums = [-1,0,1,2,-1,-4]
 * 输出：[[-1,-1,2],[-1,0,1]]
 * 示例 2：
 * <p>
 * 输入：nums = []
 * 输出：[]
 * 示例 3：
 * <p>
 * 输入：nums = [0]
 * 输出：[]
 * <p>
 * <p>
 * 提示：
 * <p>
 * 0 <= nums.length <= 3000
 * -105 <= nums[i] <= 105
 *
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode7_15 {

    public List<List<Integer>> threeSum2(int[] nums) {
        // 存放最终所有不重复三元组结果
        List<List<Integer>> res = new ArrayList<>();

        // 边界判断：元素少于3个，不可能组成三元组，直接返回空集合
        if (nums == null || nums.length < 3) {
            return res;
        }

        // 第一步：数组升序排序
        // 1.排序后才能使用双指针
        // 2.相同数字挨在一起，方便去重
        Arrays.sort(nums);
        int n = nums.length;

        // 外层循环：固定三元组第一个数字 nums[i]
        for (int i = 0; i < n; i++) {
            // 优化：如果当前第一个数字已经大于0
            // 数组升序，后面所有数字 >= nums[i]>0，三个正数相加不可能等于0，直接退出循环
            if (nums[i] > 0) {
                break;
            }

            // ✅第一层去重：跳过重复的第一个数，避免产生重复三元组
            // i>0防止下标越界；和前一个数字相等，说明该情况已经处理过
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // 定义双指针
            // left：i下一位，作为第二个数
            int left = i + 1;
            // right：数组末尾，作为第三个数
            int right = n - 1;

            // 双指针向内收缩搜索，left不能等于right，三个数下标必须互不相同
            while (left < right) {
                // 计算三数之和
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    // 找到一组符合条件的三元组，加入结果集
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // ✅第二层去重：left指针跳过后续相同元素
                    // 防止 [ -1,0,1 ] 多次重复出现
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    // ✅第三层去重：right指针跳过前面相同元素
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }

                    // 当前组合处理完毕，同时收缩左右指针，寻找下一组解
                    left++;
                    right--;

                } else if (sum < 0) {
                    // 总和小于目标0，需要增大总和
                    // 数组升序，左指针右移，数字变大
                    left++;
                } else {
                    // 总和大于目标0，需要减小总和
                    // 右指针左移，数字变小
                    right--;
                }
            }
        }
        return res;
    }

    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        // 边界判断：元素少于3个，不可能组成三元组，直接返回空集合
        if (nums == null || nums.length < 3) {
            return result;
        }

        Arrays.sort(nums);
        int length = nums.length;

        for (int i = 0; i < length; i++) {

            if (nums[i] > 0) {
                break;
            }

            // 目标值去重
            if (i > 0 && nums[i] == nums[i - 1]) {
                //i指向重复元素的右侧，这样重复的只计算一次
                continue;
            }


            int left = i + 1;
            int right = length - 1;

            while (left < right) {
                int leftVal = nums[left];
                int rightVal = nums[right];
                int target = nums[i];

                int sum = target + leftVal + rightVal;

                if (sum == 0) {
                    result.add(Arrays.asList(target,leftVal, rightVal));

                    // left指针去重：跳过相同值
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    // right指针去重：跳过相同值
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }

                    left ++;
                    right --;
                } else if (sum > 0) {
                    right--;
                } else {
                    left++;
                }

            }
        }

        return result;
    }

    public static void main(String[] args) {
        LeetCode7_15 sol = new LeetCode7_15();
        System.out.println(sol.threeSum(new int[]{-1, 0, 1, 2, -1, -4})); // [[-1,-1,2],[-1,0,1]]
        System.out.println(sol.threeSum(new int[]{})); //[]
        System.out.println(sol.threeSum(new int[]{0})); //[]
    }
}
