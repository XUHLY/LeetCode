package com.leyoung.algorithm.hot100;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L6_15 {

    /**
     * 双指针
     */
    public List<List<Integer>> threeSum(int[] nums) {
        if (nums == null || nums.length == 0) {
            return Collections.emptyList();
        }

        Arrays.sort(nums);

        int len = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < len; i++) {
            // 如果当前值和上次值一样，直接跳过，不重复枚举
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // 双指针
            // 第三个指针从右往左
            int k = len - 1;
            int target = -nums[i];
            // 第二个指针j 从 i+1 开始，往右走。同时也不枚举重复值
            for (int j = i + 1; j < len; j++) {
                // 如果当前值和上次值一样，直接跳过，不重复枚举
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                // 若大于目标值，k一直减，且k 要保证在k的右侧
                while (j < k && nums[j] + nums[k] > target) {
                    k--;
                }

                // 如果指针重合，随着j的增加，必然不会有满足的情况
                if (j == k) {
                    break;
                }

                // 满足三数之和为零，且三个位置不相等
                if (nums[j] + nums[k] == target) {
                    ArrayList<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(nums[k]);
                    ans.add(list);
                }
            }


        }
        return ans;
    }


    public List<List<Integer>> threeSum2(int[] nums) {
        if (nums == null || nums.length == 0) {
            return Collections.emptyList();
        }

        Arrays.sort(nums);

        int len = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < len; i++) {
            // 如果当前值和上次值一样，直接跳过，不重复枚举
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // 双指针
            int left = i + 1;
            // 第三个指针从右往左
            int right = len - 1;
            int target = -nums[i];

            while (left < right) {
                int sum = nums[left] + nums[right];

                if (sum == target) {
                    ArrayList<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[left]);
                    list.add(nums[right]);
                    ans.add(list);

                    left++;
                    right--;

                    // 跳过重复元素
                    while (left < right && nums[left] == nums[left - 1]) {
                        left ++;
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right --;
                    }
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        L6_15 sol = new L6_15();
        System.out.println(sol.threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
        System.out.println(sol.threeSum2(new int[]{-1, 0, 1, 2, -1, -4}));
    }
}
