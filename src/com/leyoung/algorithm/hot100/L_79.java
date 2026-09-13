package com.leyoung.algorithm.hot100;

/**
 * @author huangliyang
 * @description
 * @date 2026/9/13
 */
public class L_79 {

    int[][] directions = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    boolean flag = false;

    public boolean exist(char[][] board, String word) {
        int rowLen = board.length;
        int colLen = board[0].length;

        boolean[][] visited = new boolean[rowLen][colLen];
        for (int row = 0; row < rowLen; row++) {
            for (int col = 0; col < colLen; col++) {
                // 只在首字母匹配时才开启回溯
                if (board[row][col] == word.charAt(0)) {
                    visited[row][col] = true;
                    StringBuilder path = new StringBuilder();
                    path.append(board[row][col]);
                    backtract(row, col, board, path, word, visited);
                    visited[row][col] = false;
                    // 已经找到，直接提前返回
                    if (flag) {
                        return true;
                    }
                }
            }
        }

        return flag;
    }

    private void backtract(int currRow, int currCol, char[][] board, StringBuilder path, String word,
                           boolean[][] visited) {
        if (flag) {
            return;
        }

        if (path.length() == word.length()) {
            flag = path.toString().equals(word);
            return;
        }


        for (int i = 0; i < directions.length; i++) {

            int[] direction = this.directions[i];
            int rd = direction[0];
            int cd = direction[1];

            // =========修复重点：用临时变量nr nc，不修改currRow currCol！=======
            int nr = currRow + rd;
            int nc = currCol + cd;

            if (nr < 0 || nr >= board.length
                    || nc < 0 || nc >= board[0].length) {
                continue;
            }

            if (visited[nr][nc]) {
                continue;
            }

            visited[nr][nc] = true;
            path.append(board[nr][nc]);
            backtract(nr, nc, board, path, word, visited);
            path.deleteCharAt(path.length() - 1);
            visited[nr][nc] = false;

        }
    }

    public static void main(String[] args) {
        L_79 sol = new L_79();
        System.out.println(sol.exist(new char[][]{{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}},
                "ABCCED"));
    }
}