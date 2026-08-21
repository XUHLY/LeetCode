package com.leyoung.algorithm.offer;

import java.util.ArrayList;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode(int x) { val = x; }
 * }
 */
public class LeetCode48_297_Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {

        if (root == null) {
            return "";
        }

        ArrayList<Integer> result = new ArrayList<>();
        result.add(root.val);
        dfs(root, result);

        return result.toString();

    }

    private void dfs(TreeNode root, ArrayList<Integer> result) {
        if (root == null) {
            return;
        }

        if (root.left != null) {
            result.add(root.left.val);
        } else {
            result.add(null);
        }


        if (root.right != null) {
            result.add(root.right.val);
        } else {
            result.add(null);
        }

        dfs(root.left, result);
        dfs(root.right, result);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data == null || data.length() == 0) {
            return null;
        }
        String replace = data.replace("[", "")
                .replace("]", "")
                .replace(" ","");

        String[] splits = replace.split(",");
        TreeNode root = new TreeNode(Integer.parseInt(splits[0]));

        dfsDes(root, splits);

        return root;
    }

    int index = 0;
    private void dfsDes(TreeNode root,  String[] splits) {

        if (root == null) {
            return;
        }

        int leftIndex = ++ index;
        int rightIndex = ++ index;

        if (leftIndex > splits.length || rightIndex > splits.length) {
            return;
        }

        String leftValStr = splits[leftIndex];
        root.left = "null".equals(leftValStr) ? null : new TreeNode(Integer.parseInt(leftValStr));

        String rightValStr = splits[rightIndex];
        root.right = "null".equals(rightValStr) ? null : new TreeNode(Integer.parseInt(rightValStr));

        dfsDes(root.left, splits);
        dfsDes(root.right, splits);
    }

    public static void main(String[] args) {
        LeetCode48_297_Codec ser = new LeetCode48_297_Codec();

        TreeNode root = new TreeNode(1,
                new TreeNode(2),
                new TreeNode(3, new TreeNode(4,new TreeNode(6),new TreeNode(7)), new TreeNode(5)));

        String serialize = ser.serialize(root);
        TreeNode deserialize = ser.deserialize(serialize);
        System.out.println(deserialize);
    }

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
        }

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser =new Codec(); 
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));