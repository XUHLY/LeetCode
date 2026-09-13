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
                visited[row][col] = true;
                StringBuilder path = new StringBuilder();
                path.append(board[row][col]);
                backtract(row, col, board, path, word, visited);
                visited[row][col] = false;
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

            currRow = currRow + rd;
            currCol = currCol + cd;

            if (currRow < 0 || currRow >= board.length
                    || currCol < 0 || currCol >= board[0].length) {
                continue;
            }

            if (visited[currRow][currCol]) {
                continue;
            }

            visited[currRow][currCol] = true;
            path.append(board[currRow][currCol]);
            backtract(currRow, currCol, board, path, word, visited);
            path.deleteCharAt(path.length() - 1);
            visited[currRow][currCol] = false;

        }


    }

    public static void main(String[] args) {
        L_79 sol = new L_79();
        System.out.println(sol.exist(new char[][]{{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}},
                "ABCCED"));
    }
}
