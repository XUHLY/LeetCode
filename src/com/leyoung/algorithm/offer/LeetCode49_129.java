package com.leyoung.algorithm.offer;

import java.util.ArrayDeque;
import java.util.Deque;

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
class LeetCode49_129 {
    public int sumNumbers(TreeNode root) {

        dfs(root, 0);

        return sum;
    }

    int sum = 0;

    /**
     * dfs 深度优先
     *
     * @param root
     * @param parentVal
     */
    void dfs(TreeNode root, int parentVal) {
        if (root == null) {
            return;
        }

        // 当前节点数值，等于父节点值 * 10 + 当前值
        // 这样持续传递到叶子节点，就是跟节点到叶子节点的数字
        // 对叶子节点数字累加，得到总路径的和
        int currSum = parentVal * 10 + root.val;

        if (root.left == null && root.right == null) {
            // 到达叶子节点 计算累加值
            sum += currSum;
            return;
        }

        dfs(root.left, currSum);
        dfs(root.right, currSum);
    }


    /**
     * bfs  广度优先
     *
     * @param root
     * @return
     */
    public int sumNumbers2(TreeNode root) {
        if (root == null) {
            return 0;
        }

        Deque<TreeNode> nodeDeque = new ArrayDeque<>();
        Deque<Integer> numDeque = new ArrayDeque<>();

        nodeDeque.offer(root);
        numDeque.offer(root.val);


        int sum = 0;
        while (!nodeDeque.isEmpty()) {
            TreeNode node = nodeDeque.poll();
            Integer num = numDeque.poll();

            TreeNode left = node.left, right = node.right;

            if (left == null && right == null) {
                // 当前是叶子节点
                sum += num;
            }else {
                if (left != null) {
                    nodeDeque.offer(left);
                    numDeque.offer(num * 10 + left.val);
                }

                if (right != null) {
                    nodeDeque.offer(right);
                    numDeque.offer(num * 10 + right.val);
                }
            }
        }

        return sum;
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

    public static void main(String[] args) {

    }
}
