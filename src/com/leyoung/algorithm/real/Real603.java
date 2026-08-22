package com.leyoung.algorithm.real;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 题目内容
 * 在一款游戏中，炸弹人技能效果是预埋地雷。当敌人从地雷上走过时会触发地雷爆炸造成伤害。
 * 当一个地雷被引爆时，在一定距离内相邻的地雷也会被引爆，这些能够同时引爆的地雷形成一个雷区。一个雷区可以由一枚孤立地雷组成，也可以由一片有连锁爆炸反应的多枚地雷组成。
 * 现给出一组炸弹人地雷连锁爆炸关联数据，请计算有效雷区数量。
 * 地雷数量在 1 到 20 之间。输入用例保证对角线值同时为 0 或同时为 1。
 * <p>
 * 输入描述
 * 输入 n 行，每行是一个长度为 n 的 0/1 数组，元素之间用英文逗号分隔，表示地雷连锁爆炸关系矩阵 isChainExplosion。
 * isChainExplosion[i][j] 为 1 表示第 i 枚地雷和第 j 枚地雷有互相引爆关系，为 0 表示不会彼此引爆。
 * 输出描述
 * 输出有效雷区数量。
 * <p>
 * 样例 1
 * 输入：
 * 1,0
 * 0,1
 * 输出：
 * 2
 * 说明：
 * 两枚地雷互相独立，因此雷区数量为 2。
 * 样例 2
 * 输入：
 * 1,0,0
 * 0,1,1
 * 0,1,1
 * 输出：
 * 2
 * 说明：
 * 第二枚和第三枚地雷可以连锁引爆，第一枚独立，因此雷区数量为 2。
 * 样例 3
 * 输入：
 * 1,1,1
 * 1,1,1
 * 1,1,1
 * 输出：
 * 1
 * 说明：
 * 三枚地雷两两连通，形成一个雷区。
 *
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class Real603 {

    /**
     * 无向图 dfs
     */
    public int boomArea(int[][] s) {
        int boomNums = s.length;
        if (boomNums <= 1) {
            return boomNums;
        }


        // 记录炸弹是否被引爆（被访问过）
        boolean[] visited = new boolean[boomNums];
        int area = 0;
        for (int i = 0; i < boomNums; i++) {
            if (!visited[i]) {
                dfs(s, visited, boomNums, i);
                area++;
            }
        }
        return area;
    }

    private void dfs(int[][] s, boolean[] visited, int boomNums, int i) {
        for (int j = 0; j < boomNums; j++) {
            if (s[i][j] == 1 && !visited[j]) {
                // 如果i 、 j有引爆关系，且j未被访问过
                visited[j] = true;
                // 从炸弹j dfs关联炸弹，直到扫描完成
                dfs(s, visited, boomNums, j);
            }
        }
    }


    /**
     * 无向图 bfs
     */
    public int boomArea2(int[][] s) {
        int boomNums = s.length;
        if (boomNums <= 1) {
            return boomNums;
        }


        // 记录炸弹是否被引爆（被访问过）
        boolean[] visited = new boolean[boomNums];
        int area = 0;
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < boomNums; i++) {
            if (!visited[i]) {
                deque.offer(i);
                visited[i] = true; //入队即标记
                while (!deque.isEmpty()) {
                    Integer poll = deque.poll();

                    for (int j = 0; j < boomNums; j++) {
                        if (s[poll][j] == 1 && !visited[j]) {
                            visited[j] = true;
                            deque.offer(j);
                        }
                    }
                }
                area++;
            }
        }
        return area;
    }


    /**
     * 并查集
     */
    public int boomArea3(int[][] s) {
        int boomNums = s.length;
        if (boomNums <= 1) {
            return boomNums;
        }
        // 创建并初始化根集合
        int[] parent = new int[boomNums];
        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < boomNums; i++) {
            for (int j = 0; j < boomNums; j++) {
                if (s[i][j] == 1) {
                    // 两雷可以互相引爆，合并根
                    union(parent, i, j);
                }
            }
        }

        int area = 0;
        for (int i = 0; i < parent.length; i++) {
            if (parent[i] == i) {
                area++;
            }
        }

        return area;
    }

    private void union(int[] parent, int i, int j) {

        i = find(parent, i);
        j = find(parent, j);

        if (i == j) {
            return;
        }

        parent[i] = j;
    }

    private int find(int[] parent, int i) {
    /*    if (parent[i] == i) {
            return i;
        }

        return find(parent, parent[i]);

        */
        // 压缩路径
        if (parent[i] != i) {
            parent[i] = find(parent, parent[i]);
        }
        return parent[i];
    }

    public static void main(String[] args) {
        Real603 sol = new Real603();
        System.out.println(sol.boomArea(new int[][]{{1, 0}, {0, 1}})); // 2
        System.out.println(sol.boomArea(new int[][]{{1, 0, 0}, {0, 1, 1}, {0, 1, 1}})); // 2
        System.out.println(sol.boomArea(new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}})); // 1


        System.out.println(sol.boomArea2(new int[][]{{1, 0}, {0, 1}})); // 2
        System.out.println(sol.boomArea2(new int[][]{{1, 0, 0}, {0, 1, 1}, {0, 1, 1}})); // 2
        System.out.println(sol.boomArea2(new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}})); // 1

        System.out.println(sol.boomArea3(new int[][]{{1, 0}, {0, 1}})); // 2
        System.out.println(sol.boomArea3(new int[][]{{1, 0, 0}, {0, 1, 1}, {0, 1, 1}})); // 2
        System.out.println(sol.boomArea3(new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}})); // 1

    }
}
