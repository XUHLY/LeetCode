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
class LeetCode45_513 {


    /**
     * BFS 广度优先  层序遍历  自己做的
     *
     * @param root
     * @return
     */
    public int findBottomLeftValue(TreeNode root) {
        // 记录最后一层的所有节点，第一个就是最左节点
        Deque<TreeNode> result = new ArrayDeque<>();

        Deque<TreeNode> deque = new ArrayDeque<>();
        deque.offer(root);
        while (!deque.isEmpty()) {
            int len = deque.size();
            // 当前层是否是最底层
            boolean isDeep = true;
            while (len > 0) {
                TreeNode poll = deque.poll();
                isDeep = isDeep && (poll.left == null && poll.right == null);

                result.offer(poll);

                if (poll.left != null) {
                    deque.offer(poll.left);
                }

                if (poll.right != null) {
                    deque.offer(poll.right);
                }
                len--;
            }

            // 当前层还不是最后一层  清空结果队列
            if (!isDeep) {
                result.clear();
            }

        }

        return result.peekFirst().val;
    }


    /**
     * BFS 广度优先  层序遍历  更优做法
     *
     * @param root
     * @return
     */
    public int findBottomLeftValue2(TreeNode root) {

        int result = 0;
        Deque<TreeNode> deque = new ArrayDeque<>();
        deque.offer(root);
        while (!deque.isEmpty()) {
            TreeNode poll = deque.poll();

            // 重点  这里更层序遍历不一样
            // 先遍历右边节点，再遍历左边节点，这样就能保证最后访问的元素就是最底层、最左的元素， wtm  比自己写的简洁多了  hhh
            if (poll.right != null) {
                deque.offer(poll.right);
            }

            if (poll.left != null) {
                deque.offer(poll.left);
            }

            // 注意：题目中的最左侧节点，并不是一定是左孩子结点，而是当前深度，整体处于最左侧的节点
            result = poll.val;
        }

        return result;
    }


    /**
     * DFS 深度优先  前序遍历
     */
    public int findBottomLeftValue3(TreeNode root) {
        // 至少有一个节点，结果值初始化
        curVal = root.val;
        dfs(root, 0);
        return curVal;
    }

    int curVal = 0;
    // 当前到达的最大深度
    int currentHeight = 0;

    void dfs(TreeNode parent, int height) {
        if (parent == null) {
            return;
        }
        dfs(parent.left, height + 1);
        dfs(parent.right, height + 1);

        // 说明当前深度是第一次访问，前序遍历每个深度第一次访问的节点，一定是当前深度最左侧的节点
        // 注意：题目中的最左侧节点，并不是一定是左孩子结点，而是当前深度，整体处于最左侧的节点
        if (currentHeight < height) {
            currentHeight = height;
            curVal = parent.val;
        }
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

        LeetCode45_513 obj = new LeetCode45_513();
        System.out.println(obj.findBottomLeftValue(root));
    }
}

/**
 * Your CBTInserter object will be instantiated and called as such:
 * CBTInserter obj = new CBTInserter(root);
 * int param_1 = obj.insert(v);
 * TreeNode param_2 = obj.get_root();
 */