package com.leyoung.algorithm.hot100;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L58_39 {

    /**
     * 自己解答  回溯加去重  效率不高
     */
    public List<List<Integer>> combinationSum(int[] candidates, int target) {


        List<List<Integer>> result = new ArrayList<>();
        List<Integer> tmpList = new ArrayList<>();
        backtrack(0, 0, candidates, target, result, tmpList);
        return result;
    }

    private void backtrack(int currIdx, int currSum, int[] candidates, int target, List<List<Integer>> result,
                           List<Integer> tmpList) {
        if (currSum == target) {
            List<Integer> list = new ArrayList<>(tmpList);
            Collections.sort(list);

            if (result.contains(list)) {
                return;
            }

            result.add(list);
            return;
        }

        if (currSum > target) {
            return;
        }

        for (int i = 0; i < candidates.length; i++) {
            int currNum = candidates[i];

            currSum += currNum;
            tmpList.add(currNum);

            backtrack(currIdx + 1, currSum, candidates, target, result, tmpList);

            currSum -= currNum;
            tmpList.remove(tmpList.size() - 1);
        }

    }


    /**
     * 优化，回溯
     */
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {


        List<List<Integer>> result = new ArrayList<>();
        List<Integer> tmpList = new ArrayList<>();
        backtrack2(0, 0, candidates, target, result, tmpList);
        return result;
    }

    private void backtrack2(int currIdx, int currSum, int[] candidates, int target, List<List<Integer>> result,
                            List<Integer> tmpList) {
        if (currSum == target) {
            List<Integer> list = new ArrayList<>(tmpList);
            result.add(list);
            return;
        }

        if (currSum > target) {
            return;
        }

        for (int i = currIdx; i < candidates.length; i++) {
            int currNum = candidates[i];
            tmpList.add(currNum);
            backtrack2(i, currSum + currNum, candidates, target, result, tmpList);
            tmpList.remove(tmpList.size() - 1);
        }

    }

    /**
     * 官解
     */
    public List<List<Integer>> combinationSum3(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        dfs(ans, temp, 0, 0, candidates, target);
        return ans;
    }

    public void dfs(List<List<Integer>> ans, List<Integer> temp, int index, int sum, int[] candidates, int target) {
        if (sum >= target) {
            if (sum == target) {
                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        for (int i = index; i < candidates.length; i++) {
            temp.add(candidates[i]);
            dfs(ans, temp, i, sum + candidates[i], candidates, target);
            temp.remove(temp.size() - 1);
        }
    }


    public static void main(String[] args) {
        L58_39 sol = new L58_39();
//        System.out.println(sol.combinationSum(new int[]{2, 3, 6, 7}, 7));
//        System.out.println(sol.combinationSum(new int[]{2, 3, 5}, 8));
//        System.out.println(sol.combinationSum2(new int[]{2, 3, 5}, 8));
        System.out.println(sol.combinationSum3(new int[]{2, 3, 5}, 8));
    }
}
