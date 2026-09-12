package com.leyoung.algorithm.hot100;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L91_62 {

    /**
     * dfs 超时
     */
    public int uniquePaths1(int m, int n) {
        sum = 0;
        dfs(0, 0, m, n);
        return sum;
    }

    int sum = 0;
    int[][] directions = {{1, 0}, {0, 1}};

    private void dfs(int row, int col, int rows, int cols) {
        if (row == rows - 1 && col == cols - 1) {
            sum++;
            return;
        }


        for (int[] direction : directions) {
            int right = direction[0];
            int down = direction[1];

            int nextRow = row + down;
            int nextCol = col + right;

            if (nextCol >= cols || nextRow >= rows) {
                continue;
            }

            dfs(nextRow, nextCol, rows, cols);
        }

    }


    /**
     * 动态规划
     */
    public int uniquePaths(int m, int n) {

        int[][] dp = new int[m][n];

        // 从0,0 走到第一列任意点，都只有一种路径
        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }

        // // 从0,0 走到第一行任意点，都只有一种路径
        for (int i = 0; i < n; i++) {
            dp[0][i] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                // 状态转移方程
                // 走到i，j 的路径 = 走到上面一个的路径 + 走到左边一个的路径
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];
    }

    /**
     * 动态规划，滚动数组代替上面的二维数组
     *
     * 此外，由于 f(i,j) 仅与第 i 行和第 i−1 行的状态有关，
     * 因此我们可以使用滚动数组代替代码中的二维数组，使空间复杂度降低为 O(n)。
     */
    public int uniquePaths2(int m, int n) {
        int[] f = new int[n];
        for (int i = 0; i < n; ++i) {
            f[i] = 1;
        }
        for (int i = 1; i < m; ++i) {
            for (int j = 1; j < n; ++j) {
                f[j] += f[j - 1];
            }
        }
        return f[n - 1];
    }




    public static void main(String[] args) {
        L91_62 sol = new L91_62();
        System.out.println(sol.uniquePaths(3, 7)); // 28
        System.out.println(sol.uniquePaths(3, 2)); // 3
        System.out.println(sol.uniquePaths(7, 3)); // 28
        System.out.println(sol.uniquePaths(3, 3)); // 6
    }
}
