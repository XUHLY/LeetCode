package com.leyoung.algorithm.offer;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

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
class LeetCode43_919_CBTInserter {
    TreeNode root;
    // 用于存放可以插入数据的节点，层序遍历判断
    LinkedList<TreeNode> canInsert = new LinkedList<>();

    public LeetCode43_919_CBTInserter(TreeNode root) {
        this.root = root;


        // 用于支持层序遍历的队列
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        // 层序遍历
        while (!queue.isEmpty()) {
            TreeNode curr = queue.poll();
            if (curr.left != null)
                queue.offer(curr.left);

            if (curr.right != null)
                queue.offer(curr.right);

            // 若当前节点左右孩子任一为空，说明是可以插入的节点，放到队列中
            if (!(curr.left != null && curr.right != null)) {
                // 由于当前层序遍历，左孩子结点先入队列，放到可插入队列也左节点先进，
                // 这样正好契合完全二叉树的规则，需要插入时，也是左孩子先填满出队列，然后轮到右孩子
                canInsert.offer(curr);
            }
        }
    }

    public int insert(int v) {
        TreeNode insertNode = new TreeNode(v);

        TreeNode first = canInsert.peek();
        if (first.left == null) {
            first.left = insertNode;
        } else {
            first.right = insertNode;
            canInsert.poll();
        }

        canInsert.offer(insertNode);
        return first.val;
    }


    public TreeNode get_root() {
        return root;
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
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3, new TreeNode(5), null));

        LeetCode43_919_CBTInserter obj = new LeetCode43_919_CBTInserter(root);
        System.out.println(obj.insert(7));
        System.out.println(obj.insert(8));
        System.out.println(obj.get_root());
    }
}

/**
 * Your CBTInserter object will be instantiated and called as such:
 * CBTInserter obj = new CBTInserter(root);
 * int param_1 = obj.insert(v);
 * TreeNode param_2 = obj.get_root();
 */