package com.leyoung.algorithm.hot100;

import java.util.ArrayList;
import java.util.List;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L56_78 {

    public List<List<Integer>> subsets(int[] nums) {

        int len = nums.length;
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> tmp = new ArrayList<>();


        // 枚举数组对应的二进制
        for (int mask = 0; mask < 1 << len; mask++) {
            tmp.clear();

            for (int i = 0; i < len; i++) {
                //
                if ((mask & (1 << i)) != 0) {
                    tmp.add(nums[i]);
                }
            }

            result.add(new ArrayList<>(tmp));
        }

        return result;
    }

    public List<List<Integer>> subsets2(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> tmp = new ArrayList<>();

        dfs(0, nums, result, tmp);

        return result;
    }

    private void dfs(int curr, int[] nums,
                     List<List<Integer>> result, List<Integer> tmp) {

        if (curr == nums.length) {
            result.add(new ArrayList<>(tmp));
            return;
        }

        tmp.add(nums[curr]);
        dfs(curr + 1, nums, result, tmp);
        tmp.remove(tmp.size() -1);
        dfs(curr + 1, nums, result, tmp);
    }

    public static void main(String[] args) {
        L56_78 sol = new L56_78();
        System.out.println(sol.subsets(new int[]{1, 2, 3}));
        System.out.println(sol.subsets2(new int[]{1, 2, 3}));
    }
}
