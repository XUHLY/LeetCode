package com.leyoung.algorithm.real;

import java.util.Scanner;

/**
 * @author huangliyang
 * @description 题目内容
 * 四年校园时光即将结束，小明和室友计划一次难忘的毕业旅行。他们准备从 A 城市出发，前往他们已经久仰的 B 城市。两座城市之间有多种出行方案，既可直达，也可途经其他城市中转，每条路线的费用不相同。
 * 请帮助他们在预算 w 内，找到花费最少的路线。
 * 出发城市编号为 1，目的地城市编号为 n。
 * 每条路线的起点和终点都不相同，且只能单方向通行。
 * 从城市 u 到城市 v，不存在多条不同费用的路线。
 * <p>
 * 输入描述
 * 第一行有三个整数 n m w，分别表示城市数量、路线数量和最大预算。
 * 城市数量满足 2 <= n <= 100。
 * 路线数量满足 1 <= m <= 1000。
 * 最大预算满足 1 <= w <= 100000。
 * 接下来 m 行，每行三个整数 u v cost，表示从 u 到 v 的单向路线费用。
 * 起点城市和终点城市满足 1 <= u, v <= n 且 u != v。
 * 路线费用满足 1 <= cost <= 100000。
 * 输出描述
 * 若存在满足预算的最优路线，返回最小花费。
 * 若不存在满足预算的路线，则返回 -1。
 * 样例 1
 * 输入：
 * 3 3 10
 * 1 2 5
 * 2 3 5
 * 1 3 8
 * 输出：
 * 8
 * 说明：
 * 从城市 1 到城市 3，直达花费 8，在预算内且比中转路径 10 更优。
 * 样例 2
 * 输入：
 * 4 4 20
 * 1 2 5
 * 2 3 5
 * 3 4 5
 * 1 4 25
 * 输出：
 * 15
 * 说明：
 * 直达 25 超出预算，路径 1 到 2 到 3 到 4 花费 15，为最小可行方案。
 * 样例 3
 * 输入：
 * 3 3 5
 * 1 2 3
 * 2 3 3
 * 1 3 10
 * 输出：
 * -1
 * 说明：
 * 所有从 1 到 3 的路径都超过预算 5，因此输出 -1。
 * @date 2026/8/20
 */
public class Real592 {

    public int min() {
        Scanner scanner = new Scanner(System.in);
        String first = scanner.nextLine();

        String[] firsts = first.split(" ");
        int cities = Integer.parseInt(firsts[0]);
        int lines = Integer.parseInt(firsts[1]);
        int maxMoney = Integer.parseInt(firsts[2]);

        // 构邻接姐矩阵
        int[][] grid = new int[cities][cities];
        for (int i = 0; i < lines; i++) {
            String second = scanner.nextLine();
            String[] ss = second.split(" ");

            int u = Integer.parseInt(ss[0]);
            int v = Integer.parseInt(ss[1]);
            int cost = Integer.parseInt(ss[2]);

            grid[u - 1][v - 1] = cost;
        }

        // 从0（城市1）出发 到cities -1(城市n)
        dfs(grid, 0, cities - 1, 0, 1);

        return minMoney > maxMoney ? -1 : minMoney;
    }

    int minMoney = Integer.MAX_VALUE;

    private void dfs(int[][] grid, int start, int end, int cost, int stepCnt) {
        //剪枝1：路径节点数超过总城市数，出现环路，直接返回
        if (stepCnt > grid.length) {
            return;
        }
        //剪枝2：已经超过预算，或者已经大于当前找到最优解，不用继续搜
        if (cost >= minMoney) {
            return;
        }

        if (start == end) {
            // 到达目的地
            minMoney = Math.min(cost, minMoney);
            return;
        }

        for (int i = 0; i < grid.length; i++) {
            // 连通
            if (grid[start][i] > 0) {
                dfs(grid, i, end, cost += grid[start][i], stepCnt + 1);
            }
        }

    }

    public static void main(String[] args) {
        Real592 real592 = new Real592();
        System.out.println(real592.min());
    }
}
