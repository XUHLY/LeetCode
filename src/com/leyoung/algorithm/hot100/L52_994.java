package com.leyoung.algorithm.hot100;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L52_994 {

    public int orangesRotting(int[][] grid) {
        int rowLen = grid.length;
        int colLen = grid[0].length;
        Deque<Integer> deque = new ArrayDeque<>();

        // 1. 先遍历一遍：所有腐烂橘子【全部入队】（多源起点）
        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (grid[i][j] == 2) {
                    deque.offer(i * colLen + j);
                }
            }
        }

        // 四个方向：上下左右
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int minute = 0;

        // 2. BFS 分层遍历（一层 = 1分钟扩散）
        while (!deque.isEmpty()) {
            int size = deque.size(); // 当前这一层有多少腐烂橘子
            boolean hasRot = false;

            for (int k = 0; k < size; k++) {
                Integer poll = deque.poll();
                int currRow = poll / colLen;
                int currCol = poll % colLen;

                for (int[] dir : dirs) {
                    int nr = currRow + dir[0];
                    int nc = currCol + dir[1];
                    // 在边界内 并且 是新鲜橘子
                    if (nr >= 0 && nr < rowLen && nc >= 0 && nc < colLen && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;
                        deque.offer(nr * colLen + nc);
                        hasRot = true; // 本轮发生了腐烂扩散，时间+1
                    }
                }
            }
            if (hasRot) {
                minute++;
            }
        }

        // 3. 检查是否还有残留新鲜橘子
        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (grid[i][j] == 1) {
                    return -1;
                }
            }
        }
        return minute;
    }


    public static void main(String[] args) {
        L52_994 sol = new L52_994();
        System.out.println(sol.orangesRotting(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}));
    }
}
