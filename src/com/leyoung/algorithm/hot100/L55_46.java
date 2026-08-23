package com.leyoung.algorithm.hot100;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L55_46 {

    /**
     * 回溯  原地交换
     * @param nums
     * @return
     */
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int len = nums.length;
        // 边界：只有一个数字，直接返回
        if (len == 1) {
            result.add(Collections.singletonList(nums[0]));
            return result;
        }

        // 把原始数组转为 List，方便 Collections.swap
        List<Integer> output = new ArrayList<>();
        for (int num : nums) {
            output.add(num);
        }

        // first = 0：从第0个位置开始固定
        backtrack(len, output, result, 0);

        return result;
    }

    // first：当前要确定的下标（固定第first位）
    private void backtrack(int len, List<Integer> output, List<List<Integer>> result, int first) {
        // 终止条件：first走到数组末尾，所有位置全部固定，得到一组完整排列
        if (first == len) {
            result.add(new ArrayList<>(output)); // 拷贝保存！
            return;
        }

        // i 从 first 开始遍历后面所有数字，轮流交换到 first 位置
        for (int i = first; i < len; i++) {
            // 1. 做选择：交换，把 output[i] 放到 first 位置
            Collections.swap(output, first, i);

            // 2. 递归：去固定下一个位置 first+1
            backtrack(len, output, result, first + 1);

            // 3. 回溯撤销：交换回来，恢复现场，尝试下一个 i
            Collections.swap(output, first, i);
        }
    }




    List<List<Integer>> res = new ArrayList<>();

    /**
     * 回溯，标记访问
     * @param nums
     * @return
     */
    public List<List<Integer>> permute2(int[] nums) {
        if (nums == null || nums.length == 0) return res;
        boolean[] used = new boolean[nums.length]; // 标记下标是否使用
        List<Integer> path = new ArrayList<>();
        backtrack(nums, used, path);
        return res;
    }

    void backtrack(int[] nums, boolean[] used, List<Integer> path) {
        // 终止条件：当前路径长度等于数组长度，找到一组全排列
        if (path.size() == nums.length) {
            res.add(new ArrayList<>(path)); // 一定要新建集合保存！不能直接add(path)
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue; // 该数字已经选过，跳过

            // 1. 做选择
            used[i] = true;
            path.add(nums[i]);

            // 2. 递归向下
            backtrack(nums, used, path);

            // 3. 回溯：撤销选择
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        L55_46 sol = new L55_46();
        System.out.println(sol.permute(new int[]{1, 2, 3}));
    }
}
