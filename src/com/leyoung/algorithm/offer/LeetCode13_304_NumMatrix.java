package com.leyoung.algorithm.offer;

class LeetCode13_304_NumMatrix {

    int[][] pre;

    public LeetCode13_304_NumMatrix(int[][] matrix) {
        // 构造二维数组每行的前缀和
        int rows = matrix.length;
        if (rows > 0) {
            int cols = matrix[0].length;
            pre = new int[rows][cols + 1];

            for (int i = 0; i < rows; i++) {
                pre[i][0] = 0;
                for (int col = 0; col < cols; col++) {
                    pre[i][col + 1] += pre[i][col] + matrix[i][col];
                }
            }

        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        int sum = 0;
        // 合计每行指定去前缀区间和
        for (int i = row1; i <= row2; i++) {
            sum += pre[i][col2 + 1] - pre[i][col1];
        }
        return sum;
    }

    public static void main(String[] args) {

        LeetCode13_304_NumMatrix numMatrix = new LeetCode13_304_NumMatrix(new int[][]
                {
                        {3, 0, 1, 4, 2},
                        {5, 6, 3, 2, 1},
                        {1, 2, 0, 1, 5},
                        {4, 1, 0, 1, 7},
                        {1, 0, 3, 0, 5}
                });
        System.out.println(numMatrix.sumRegion(2, 1, 4, 3)); // return 8 (红色矩形框的元素总和)
        System.out.println(numMatrix.sumRegion(1, 1, 2, 2)); // return 11 (绿色矩形框的元素总和)
        System.out.println(numMatrix.sumRegion(1, 2, 2, 4)); // return 12 (蓝色矩形框的元素总和)
    }
}