package com.leyoung.algorithm.leetcode;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L547 {


    /**
     * DFS
     */
    public int findCircleNum(int[][] isConnected) {
        int cities = isConnected.length;

        // 用于存放节点是否被访问过
        boolean[] visited = new boolean[cities];
        int provinces = 0;
        for (int i = 0; i < isConnected.length; i++) {
            if (!visited[i]) {
                // 某节点还没被访问过，则dfs
                dfs(isConnected, visited, cities, i);
                provinces++;
            }
        }
        return provinces;
    }

    private void dfs(int[][] isConnected, boolean[] visited,
                     int cities, int i) {
        for (int j = 0; j < cities; j++) {
            // i、j连通，且j还未被访问过
            if (isConnected[i][j] == 1 && !visited[j]) {
                visited[j] = true;
                // 从j继续访问其他元素
                dfs(isConnected, visited, cities, j);
            }
        }

    }

    /**
     * BFS
     */
    public int findCircleNum2(int[][] isConnected) {

        int cities = isConnected.length;
        boolean[] visited = new boolean[cities];
        int provinces = 0;

        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < cities; i++) {
            // 如果当前节点尚未被访问过，则从该节点BFS
            if (!visited[i]) {
                queue.offer(i);

                while (!queue.isEmpty()) {
                    // 节点弹出并标记已访问
                    Integer j = queue.poll();
                    visited[j] = true;

                    // 连通的节点放入队列
                    for (int k = 0; k < cities; k++) {
                        // 连通的节点放入队列
                        if (isConnected[j][k] == 1 && !visited[k]) {
                            queue.offer(k);
                        }
                    }
                }
                provinces++;
            }
        }
        return provinces;
    }



    /**
     * 并查集
     */
    public int findCircleNum3(int[][] isConnected) {

        int cities = isConnected.length;


        // 构造并查集初始化 根指向自己
        int[] parent = new int[cities];
        for (int i = 0; i < cities; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < cities; i++) {
            for (int j = i + 1; j < cities; j++) {
                if (isConnected[i][j] == 1) {
                    // 如果i、j连通，则合并
                    union(parent,i,j);
                }
            }
        }

        int provinces = 0;

        for (int i = 0; i < parent.length; i++) {
            // 并查集合并多最后，有几个根值等于自己，就带表有几个集合，这里表现为有几个省份
            if (parent[i] == i) {
                provinces ++;
            }
        }

        return provinces;
    }

    /**
     * i j 连通  这里合并，把i的根设置成j
     */
    private void union(int[] parent, int i, int j) {
        i = find(parent,i);
        j = find(parent,j);
        if (i == j) {
            return;
        }
        parent[i] = j;
    }

    private int find(int[] parent,int x) {


        /*
        未压缩路径
        if(parent[x] == x){
            return x;
        }
        return find(parent, parent[x]);
*/

        // 压缩路径
        if(parent[x] != x){
            parent[x] = find(parent,parent[x]); //父直接改成根
        }
        return parent[x];
    }

    public static void main(String[] args) {
        L547 l547 = new L547();
//        System.out.println(l547.findCircleNum(new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}));
//        System.out.println(l547.findCircleNum2(new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}));
        System.out.println(l547.findCircleNum3(new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}));
    }
}
