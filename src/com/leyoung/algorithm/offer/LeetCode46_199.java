package com.leyoung.algorithm.offer;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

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
class LeetCode46_199 {


    /**
     * dfs 深度优先
     *
     * @param root
     * @return
     */
    public List<Integer> rightSideView(TreeNode root) {

        List<Integer> result = new ArrayList<>();

        dfs(root, 0, result);

        return result;

    }

    int curHeight = -1;

    private void dfs(TreeNode root, int height, List<Integer> result) {

        if (root == null) return;

        if (curHeight < height) {
            // 当前访问的最大深度，小于现在进入的深度，说明该深度是第一次访问
            // 本dfs用的是 根 右  左的顺序，每个深度访问的第一个元素，必定是右边可以看见的那个节点
            curHeight = height;
            result.add(root.val);
        }

        if (root.right != null) {
            dfs(root.right, height + 1, result);
        }

        if (root.left != null) {
            dfs(root.left, height + 1, result);
        }
    }


    /**
     * BFS 广度优先
     *
     * @param root
     * @return
     */

    public List<Integer> rightSideView1(TreeNode root) {

        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Deque<TreeNode> deque = new ArrayDeque<>();
        deque.offer(root);

        // 层序遍历，当前每次循环，保存的是每层所有节点，最右边（注意：最右边的概念不等同于右孩子）先入队列
        // 故结果集取每层第一个节点即可
        while (!deque.isEmpty()) {

            // 每一层第一个节点就是右边能看到的节点
            result.add(deque.peek().val);

            int len = deque.size();
            while (len > 0) {
                TreeNode poll = deque.poll();

                if (poll.right != null) {
                    deque.offer(poll.right);
                }

                if (poll.left != null) {
                    deque.offer(poll.left);
                }

                len--;
            }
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
                new TreeNode(2, new TreeNode(4), null),
                new TreeNode(3, new TreeNode(5, new TreeNode(7), null), new TreeNode(6)));

        LeetCode46_199 obj = new LeetCode46_199();
        System.out.println(obj.rightSideView(root));
    }
}
