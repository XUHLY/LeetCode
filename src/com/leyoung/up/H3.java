package com.leyoung.up;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/23
 */
public class H3 {

    /**
     * 代码中的类名、方法名、参数名已经指定，请勿修改，直接返回方法规定的值即可
     * <p>
     * 抗洪救灾
     * <p>
     * bfs 机试解答
     *
     * @param x     int整型 洪水高度
     * @param m     int整型 区块的行数
     * @param n     int整型 区块的列数
     * @param areas int整型二维数组 各区块高度
     * @return int整型
     */
    public int count_undisastered_areas(int x, int m, int n, int[][] areas) {
        // write code here

        int result = 0;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}, {-1, -1}, {-1, 1}, {1, -1}, {1, 1}};

        boolean[][] visited = new boolean[m][n];
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!visited[i][j] && areas[i][j] > x) {
                    deque.offer(i * n + j);
                    visited[i][j] = true;

                    while (!deque.isEmpty()) {
                        Integer poll = deque.poll();
                        int currRow = poll / n;
                        int currCol = poll % n;


                        for (int[] direction : directions) {

                            int rowOffset = direction[0];
                            int colOffset = direction[1];

                            int row = currRow + rowOffset;
                            int col = currCol + colOffset;

                            // 超出范围
                            if (row < 0 || row >= m || col < 0 || col >= n) {
                                continue;
                            }

                            // 已经被访问过 或者已被淹没
                            if (visited[row][col] || areas[row][col] <= x) {
                                continue;
                            }

                            int xt = row * n + col;
                            deque.offer(xt);
                            visited[row][col] = true;
                        }
                    }
                    result++;
                }
            }
        }
        return result;
    }


    private final int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1},
            {-1, -1}, {-1, 1}, {1, -1}, {1, 1}};

    /**
     * dfs
     */
    public int count_undisastered_areas2(int x, int m, int n, int[][] areas) {
        int result = 0;
        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!visited[i][j] && areas[i][j] > x) {
                    dfs(i, j, x, m, n, areas, visited);
                    result++;
                }
            }
        }
        return result;
    }

    private void dfs(int currRow, int currCol, int x, int m, int n, int[][] areas, boolean[][] visited) {
        visited[currRow][currCol] = true;
        for (int[] direction : directions) {
            int rowOffset = direction[0];
            int colOffset = direction[1];

            int row = currRow + rowOffset;
            int col = currCol + colOffset;

            if (row < 0 || row >= m || col < 0 || col >= n) {
                continue;
            }
            if (visited[row][col] || areas[row][col] <= x) {
                continue;
            }
            dfs(row, col, x, m, n, areas, visited);
        }
    }


    /**
     * 并查集版本
     * 路劲压缩+秩序合并
     */
    public int count_undisastered_areas3(int x, int m, int n, int[][] areas) {
        int result = 0;
        int total = m * n;
        UnionFind unionFind = new UnionFind(total);

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (areas[i][j] <= x) {
                    continue;
                }
                int xt = i * n + j;
                for (int[] direction : directions) {
                    int rowOffset = direction[0];
                    int colOffset = direction[1];

                    int row = i + rowOffset;
                    int col = j + colOffset;

                    if (row < 0 || row >= m || col < 0 || col >= n) {
                        continue;
                    }
                    if (areas[row][col] > x) {
                        int neighborXt = row * n + col;
                        unionFind.union(xt, neighborXt);
                    }
                }
            }
        }

        boolean[] rootVisited = new boolean[total];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (areas[i][j] > x) {
                    int xt = i * n + j;
                    int root = unionFind.find(xt);
                    if (!rootVisited[root]) {
                        rootVisited[root] = true;
                        result++;
                    }
                }
            }
        }
        return result;
    }


    static class UnionFind {
        int[] parent;
        int[] rank;

        public UnionFind(int size) {
            parent = new int[size];
            rank = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
                rank[i] = 1;
            }
        }

        public int find(int xt) {
            if (parent[xt] != xt) {
                parent[xt] = find(parent[xt]);
            }
            return parent[xt];
        }

        public void union(int xt1, int xt2) {
            int root1 = find(xt1);
            int root2 = find(xt2);
            if (root1 == root2) {
                return;
            }
            if (rank[root1] < rank[root2]) {
                parent[root1] = root2;
            } else {
                parent[root2] = root1;
                if (rank[root1] == rank[root2]) {
                    rank[root1]++;
                }
            }
        }
    }

    public static void main(String[] args) {
        H3 h1 = new H3();
//        System.out.println(h1.count_undisastered_areas(5, 3, 3, new int[][]{{0, 0, 0}, {0, 9, 0}, {0, 0, 0}})); //1
//        System.out.println(h1.count_undisastered_areas(3, 5, 5, new int[][]{{2, 2, 2, 2, 2}, {2, 9, 9, 9, 2}, {2, 9,
//                9, 9, 2}, {2, 9, 9, 9, 2}, {2, 2, 2, 2, 2}})); //1

//        System.out.println(h1.count_undisastered_areas2(5, 3, 3, new int[][]{{0, 0, 0}, {0, 9, 0}, {0, 0, 0}})); //1
//        System.out.println(h1.count_undisastered_areas2(3, 5, 5, new int[][]{{2, 2, 2, 2, 2}, {2, 9, 9, 9, 2}, {2, 9,
//                9, 9, 2}, {2, 9, 9, 9, 2}, {2, 2, 2, 2, 2}})); //1


        System.out.println(h1.count_undisastered_areas3(5, 3, 3, new int[][]{{0, 0, 0}, {0, 9, 0}, {0, 0, 0}})); //1
        System.out.println(h1.count_undisastered_areas3(3, 5, 5, new int[][]{{2, 2, 2, 2, 2}, {2, 9, 9, 9, 2}, {2, 9,
                9, 9, 2}, {2, 9, 9, 9, 2}, {2, 2, 2, 2, 2}})); //1
    }

}
