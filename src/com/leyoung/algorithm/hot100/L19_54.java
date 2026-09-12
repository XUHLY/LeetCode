package com.leyoung.algorithm.hot100;

import java.util.ArrayList;
import java.util.List;

class L19_54 {

    /**
     * 模拟
     * 通过转向遍历完所有元素
     */
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0) {
            return result;
        }

        int rowLen = matrix.length;
        int colLen = matrix[0].length;

        boolean[][] visited = new boolean[rowLen][colLen];

        // 四个方向，向右 -》 向下 -》 向左 -》 向上
        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        int directionIdx = 0;

        int total = rowLen * colLen;
        int row = 0, col = 0;

        for (int i = 0; i < total; i++) {
            result.add(matrix[row][col]);
            visited[row][col] = true;

            int nextRow = row + directions[directionIdx][0];
            int nextCol = col + directions[directionIdx][1];

            // 下一个元素超出边界，或已经被访问过，需要转向
            if (nextRow < 0 || nextRow >= rowLen
                    || nextCol < 0 || nextCol >= colLen
                    || visited[nextRow][nextCol]) {
                directionIdx = (directionIdx + 1) % 4;
            }

            row += directions[directionIdx][0];
            col += directions[directionIdx][1];
        }
        return result;
    }

    /**
     * 模拟
     * 使用四个方向坐标辅助
     * 依次 向右  向下  向左 向右遍历，一层遍历完成，同时收缩四个边界坐标（收缩一层）
     */
    public List<Integer> spiralOrder2(int[][] matrix) {

        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0) {
            return result;
        }

        int rowLen = matrix.length;
        int colLen = matrix[0].length;

        int top = 0;
        int left = 0;
        int right = colLen - 1;
        int bottom = rowLen - 1;

        // 一次while 遍历完当前层所有元素，然后集体收缩
        while (left <= right && top <= bottom) {

            // 向右遍历
            for (int i = left; i <= right; i++) {
                result.add(matrix[top][i]);
            }

            // 向下遍历
            for (int i = top + 1; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }

            // 尚未收缩到最内层，进行向左 向上遍历
            if (left < right && top < bottom) {
                // 向左遍历
                for (int i = right - 1; i > left; i--) {
                    result.add(matrix[bottom][i]);
                }

                // 向上遍历
                for (int i = bottom; i > top; i--) {
                    result.add(matrix[i][left]);
                }
            }

            left++;
            right--;
            top++;
            bottom--;
        }
        return result;
    }

    public static void main(String[] args) {
        L19_54 sol = new L19_54();
//        System.out.println(sol.spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
        System.out.println(sol.spiralOrder2(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
    }
}