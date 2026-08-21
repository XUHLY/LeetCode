package com.leyoung.algorithm.offer;

import java.util.HashMap;
import java.util.Map;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode() {}
 * TreeNode(int val) { this.val = val; }
 * TreeNode(int val, TreeNode left, TreeNode right) {
 * this.val = val;
 * this.left = left;
 * this.right = right;
 * }
 * }
 */
class LeetCode50_437 {

    Map<Long, Integer> preSumMap = new HashMap<>();

    int targetSum;

    public int pathSum(TreeNode root, int targetSum) {
        this.targetSum = targetSum;
        preSumMap.put(0L, 1);
        return dfs(root, 0L);
    }

    private int dfs(TreeNode root, Long currSum) {
        if (root == null) {
            return 0;
        }

        // 当前节点前缀和
        currSum += root.val;

        // 当前前缀和减去目标值 如果Map中有记录，则说明从某一点到当前节点的和等于目标值target
        Integer ret = preSumMap.getOrDefault(currSum - targetSum, 0);

        // 当前前缀和放入map
        preSumMap.put(currSum, preSumMap.getOrDefault(currSum, 0) + 1);

        ret += dfs(root.left, currSum);
        ret += dfs(root.right, currSum);

        // 离开节点，当前前缀和 移除
        preSumMap.put(currSum, preSumMap.getOrDefault(currSum, 0) - 1);

        return ret;
    }


    public static void main(String[] args) {
        LeetCode50_437 sol = new LeetCode50_437();

        TreeNode root = new TreeNode(10,
                new TreeNode(5,
                        new TreeNode(3, new TreeNode(3), new TreeNode(-2)),
                        new TreeNode(2, null, new TreeNode(1))),
                new TreeNode(-3, null, new TreeNode(11)));

        System.out.println(sol.pathSum(root, 8));
    }

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }


}
