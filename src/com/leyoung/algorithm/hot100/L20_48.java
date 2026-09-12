package com.leyoung.algorithm.hot100;

import java.util.*;

class L20_48 {

    public void rotate1(int[][] matrix) {

        int n = matrix.length;

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                List<Integer> list = map.getOrDefault(j, new ArrayList<>());
                list.add(0,matrix[i][j]); ;
                map.put(j,list);
            }
        }

        for (int i = 0; i < n; i++) {
            List<Integer>  row = map.get(i);
            int[] or = matrix[i];
            for (int j = 0; j < n; j++) {
                or[j] = row.get(j);
            }
        }
    }


    /**
     * 先水平翻转，再对角线翻转
     */
    public void rotate(int[][] matrix) {

        int n = matrix.length;

        // 水平翻转
        for (int i = 0; i < n >> 1; i++) {
            int[] tmp = matrix[i];
            matrix[i] = matrix[n - 1 - i];
            matrix[n - 1 - i] = tmp;
        }

        // 对角线翻转
        for (int row = 0; row < n; row++) {
            // 对角线翻转关键  col < row
            for (int col = 0; col < row; col++) {
                int tmp = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = tmp;

            }
        }
    }

    public void rotate2(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n / 2; ++i) {
            for (int j = 0; j < (n + 1) / 2; ++j) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - j - 1][i];
                matrix[n - j - 1][i] = matrix[n - i - 1][n - j - 1];
                matrix[n - i - 1][n - j - 1] = matrix[j][n - i - 1];
                matrix[j][n - i - 1] = temp;
            }
        }
    }

    public static void main(String[] args) {
        L20_48 sol = new L20_48();
        int[][] ints = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        sol.rotate1(ints);
        sol.rotate(ints);
        sol.rotate2(ints);
        System.out.println(Arrays.deepToString(ints));
    }
}