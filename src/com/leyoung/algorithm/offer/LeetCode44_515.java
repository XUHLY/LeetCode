package com.leyoung.algorithm.offer;

import java.util.*;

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
class LeetCode44_515 {


    /**
     * DFS 深度优先   使用前序遍历
     * @param root
     * @return
     */
    public List<Integer> largestValues(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        // 递归取每层最大值
        dfs(root, 0, result);
        return result;
    }


    void dfs(TreeNode root, int level, List<Integer> result) {
        if (root == null) {
            return;
        }

        if (level == result.size()) {
            // 当前深度等于结果list长度，代表当前深度第一次进入，直接放值
            result.add(root.val);
        } else {
            // 不是第一次进入，之前已经有值，与当前值比较取最大值回填
            result.set(level, Math.max(root.val, result.get(level)));
        }

        // 左右分别递归下一层，取最大值
        if (root.left != null) {
            dfs(root.left, level + 1, result);
        }

        if (root.right != null) {
            dfs(root.right, level + 1, result);
        }
    }


    /**
     * BFS 广度优先  使用层序遍历
     * @param root
     * @return
     */
    public List<Integer> largestValues2(TreeNode root) {
        if (root == null) {
            return Collections.emptyList();
        }

        List<Integer> result = new ArrayList<>();

        Deque<TreeNode> deque = new ArrayDeque<>();
        deque.offer(root);

        while (!deque.isEmpty()) {
            // 不同于广度优先搜索，这里每次把队列中所有数据都取出来，即相同深度的数据全都拿出比较
            // 这样每次循环 代表访问一次当前深度

            int len = deque.size();
            int maxVal = Integer.MIN_VALUE;

            while (len > 0) {
                TreeNode first = deque.poll();
                maxVal = Math.max(first.val,maxVal);

                if (first.left != null) {
                    deque.offer(first.left);
                }

                if (first.right != null) {
                    deque.offer(first.right);
                }
                len --;
            }
            result.add(maxVal);
        }

        return result;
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
        TreeNode root = new TreeNode(1,
                new TreeNode(3, new TreeNode(5), new TreeNode(3)),
                new TreeNode(2, null, new TreeNode(9)));

        LeetCode44_515 obj = new LeetCode44_515();
//        System.out.println(obj.largestValues(root));
        System.out.println(obj.largestValues2(root));
    }
}

/**
 * Your CBTInserter object will be instantiated and called as such:
 * CBTInserter obj = new CBTInserter(root);
 * int param_1 = obj.insert(v);
 * TreeNode param_2 = obj.get_root();
 */