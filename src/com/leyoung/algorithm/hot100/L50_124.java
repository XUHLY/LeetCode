package com.leyoung.algorithm.hot100;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L50_124 {
    /**
     * 序列中每对相邻节点之间都存在一条边。！！！！！
     * 以上是重要信息
     * 所以 每次递归选取左右子树最大的，如果为负数，则任务贡献值为 0
     */
    public int maxPathSum(TreeNode root) {
        dfs(root);
        return maxSum;
    }

    int maxSum = Integer.MIN_VALUE;

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int rootVal = root.val;

        // 递归计算左右子节点的最大贡献值
        // 只有在最大贡献值大于 0 时，才会选取对应子节点
        int leftVal = Math.max(dfs(root.left), 0);
        int rightVal = Math.max(dfs(root.right), 0);

        // 节点的最大路径和取决于该节点的值与该节点的左右子节点的最大贡献值
        maxSum = Math.max(rootVal + leftVal + rightVal, maxSum);

        // 返回节点的最大贡献值
        return rootVal + Math.max(leftVal, rightVal);
    }

    public static void main(String[] args) {
        L50_124 sol = new L50_124();
        TreeNode root = new TreeNode(1, new TreeNode(2, null, null), new TreeNode(3, null, null));
        System.out.println(sol.maxPathSum(root));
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
