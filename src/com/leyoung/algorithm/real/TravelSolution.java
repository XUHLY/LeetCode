package com.leyoung.algorithm.real;

import java.util.Scanner;

public class TravelSolution {

    private int minMoney;

    public int min() {
        Scanner scanner = new Scanner(System.in);
        String first = scanner.nextLine();
        String[] firsts = first.split(" ");
        int cities = Integer.parseInt(firsts[0]);
        int lines = Integer.parseInt(firsts[1]);
        int maxMoney = Integer.parseInt(firsts[2]);

        //邻接矩阵 grid[u][v] >0代表有边
        int[][] grid = new int[cities][cities];
        for (int i = 0; i < lines; i++) {
            String second = scanner.nextLine();
            String[] ss = second.split(" ");
            int u = Integer.parseInt(ss[0]);
            int v = Integer.parseInt(ss[1]);
            int cost = Integer.parseInt(ss[2]);
            grid[u - 1][v - 1] = cost;
        }
        scanner.close();

        //每次调用必须重置最小值
        minMoney = Integer.MAX_VALUE;
        // 参数：矩阵，当前点，终点，当前总花费，已经走的节点数量（防止环）
        dfs(grid, 0, cities - 1, 0, 1);

        return minMoney > maxMoney ? -1 : minMoney;
    }

    /**
     * @param grid 邻接矩阵
     * @param start 当前节点下标
     * @param end 终点下标
     * @param cost 当前累计花费
     * @param stepCnt 当前路径经过多少个点，最多cities个点，用来防环
     */
    private void dfs(int[][] grid, int start, int end, int cost, int stepCnt) {
        //剪枝1：路径节点数超过总城市数，出现环路，直接返回
        if (stepCnt > grid.length) {
            return;
        }
        //剪枝2：已经超过预算，或者已经大于当前找到最优解，不用继续搜
        if (cost >= minMoney) {
            return;
        }
        //到达终点
        if (start == end) {
            minMoney = Math.min(cost, minMoney);
            return;
        }

        for (int i = 0; i < grid.length; i++) {
            if (grid[start][i] > 0) {
                // 不修改cost，直接传相加之后的值，自动回溯
                dfs(grid, i, end, cost + grid[start][i], stepCnt + 1);
            }
        }
    }


    public static void main(String[] args) {
        TravelSolution sol = new TravelSolution();
        System.out.println(sol.min());
    }
}