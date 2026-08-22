package com.leyoung.algorithm.leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/21
 */
public class L200 {

    /**
     * dfs
     */
    public int numIslands(char[][] grid) {

        if (grid == null || grid.length == 0) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1') {
                    islands++;
                    dfs(grid, i, j);
                }

            }
        }

        return islands;
    }

    private void dfs(char[][] grid, int i, int j) {
        int rows = grid.length;
        int cols = grid[0].length;

        if (i < 0 || j < 0 || i >= rows || j >= cols || grid[i][j] == '0') {
            return;
        }

        // 当前方位的节点设置成0  然后向四个方向dfs
        grid[i][j] = '0';
        dfs(grid, i - 1, j);
        dfs(grid, i + 1, j);
        dfs(grid, i, j - 1);
        dfs(grid, i, j + 1);

    }


    /**
     * bfs
     */
    public int numIslands2(char[][] grid) {

        if (grid == null || grid.length == 0) {
            return 0;
        }

        int rowLen = grid.length;
        int colLen = grid[0].length;
        int islands = 0;

        for (int row = 0; row < rowLen; ++row) {
            for (int col = 0; col < colLen; ++col) {
                if (grid[row][col] == '1') {
                    grid[row][col] = '0';

                    Deque<Integer> deque = new ArrayDeque<>();
                    deque.offer(row * colLen + col);
                    while (!deque.isEmpty()) {
                        int pop = deque.poll();
                        int currRow = pop / colLen;
                        int currCol = pop % colLen;

                        if (currRow - 1 >= 0 && grid[currRow - 1][currCol] == '1') {
                            deque.offer((currRow - 1) * colLen + currCol);
                            // 访问之后置为0
                            grid[currRow - 1][currCol] = '0';
                        }

                        if (currRow + 1 < rowLen && grid[currRow + 1][currCol] == '1') {
                            deque.offer((currRow + 1) * colLen + currCol);
                            // 访问之后置为0
                            grid[currRow + 1][currCol] = '0';
                        }

                        if (currCol - 1 >= 0 && grid[currRow][currCol - 1] == '1') {
                            deque.offer(currRow * colLen + (currCol - 1));
                            // 访问之后置为0
                            grid[currRow][currCol - 1] = '0';
                        }

                        if (currCol + 1 < colLen && grid[currRow][currCol + 1] == '1') {
                            deque.offer(currRow * colLen + +(currCol + 1));
                            // 访问之后置为0
                            grid[currRow][currCol + 1] = '0';
                        }
                    }
                    islands++;
                }
            }
        }
        return islands;
    }

    public static void main(String[] args) {

    }
}
