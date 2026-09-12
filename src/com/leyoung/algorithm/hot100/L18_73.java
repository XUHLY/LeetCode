package com.leyoung.algorithm.hot100;

import java.util.Arrays;

class L18_73 {

    /**
     * 使用行列辅助数组标记某行或某列是否存在0
     * 根据标记情况，将行列全部置0,
     * 可以ac  但是不满足题目O（1）空间要求
     */
    public void setZeroes(int[][] matrix) {
        int rowLen = matrix.length;
        int colLen = matrix[0].length;

        boolean[] row = new boolean[rowLen];
        boolean[] col = new boolean[colLen];

        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (matrix[i][j] == 0) {
                    row[i] = true;
                    col[j] = true;
                }
            }
        }

        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (row[i] || col[j]) {
                    matrix[i][j] = 0;
                }
            }
        }
    }


    /**
     * 原地标记
     * 1、使用两个变量分别标记第一行、第一列是否存在 0
     * 2、遍历除第一行、第一列之外所有元素，0 所在行、列的第一行、第一列设置为 0
     * 3、根据第一行、第一列的0值，遍历更新其坐在行列全部为0
     * 4、根据标记变量，决定第一行、第一列是否全部更新成0
     *
     */
    public void setZeroes2(int[][] matrix) {
        int rowLen = matrix.length;
        int colLen = matrix[0].length;


        boolean firstRow = false, firstCol = false;

        // 标记第一列是否存在0
        for (int i = 0; i < rowLen; i++) {
            if (matrix[i][0] == 0) {
                firstCol = true;
                break;
            }
        }

        // 标记第一行是否存在 0
        for (int i = 0; i < colLen; i++) {
            if (matrix[0][i] == 0) {
                firstRow = true;
                break;
            }
        }


        // 跟去第一行第一列之外的的0元素，更新第一行、第一列对应位置为0
        for (int i = 1; i < rowLen; i++) {
            for (int j = 1; j < colLen; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // 根据第一行、第一列为0元素，更新所在行、列为0
        for (int i = 1; i < rowLen; i++) {
            for (int j = 1; j < colLen; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // 根据第一行、第一列是否存在0 标记，决定是否把第一行第一列全部更新成 0
        if (firstRow) {
            for (int i = 0; i < colLen; i++) {
                matrix[0][i] = 0;
            }
        }

        if (firstCol) {
            for (int i = 0; i < rowLen; i++) {
                matrix[i][0] = 0;
            }
        }
    }

    /**
     * 2 的优化，只使用一个变量记录第一列是否存在0
     * 倒序办理行
     * @param matrix
     */
    public void setZeroes3(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        boolean flagCol0 = false;
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) {
                flagCol0 = true;
            }
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = matrix[0][j] = 0;
                }
            }
        }
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
            if (flagCol0) {
                matrix[i][0] = 0;
            }
        }
    }

    public static void main(String[] args) {
        L18_73 sol = new L18_73();
        int[][] p = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        sol.setZeroes(p);
        System.out.println(Arrays.deepToString(p));  // [[1,0,1],[0,0,0],[1,0,1]]
    }
}