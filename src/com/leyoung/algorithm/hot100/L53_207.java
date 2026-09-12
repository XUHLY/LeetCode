package com.leyoung.algorithm.hot100;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L53_207 {

    /**
     * 超时
     */
    public boolean canFinish1(int numCourses, int[][] prerequisites) {
        if (prerequisites == null || prerequisites.length == 0) {
            return true;
        }

        Map<Integer, List<Integer>> preMap = new HashMap<>();

        for (int[] prerequisite : prerequisites) {
            List<Integer> list = preMap.getOrDefault(prerequisite[0], new ArrayList<>());
            list.add(prerequisite[1]);
            preMap.put(prerequisite[0], list);
        }


        for (int i = 0; i < numCourses; i++) {
            boolean a = dfs(i, i, 1, numCourses,preMap);
            if (a) {
                return false;
            }
        }

        return true;
    }

    private boolean dfs(int curr, int head, int count, int numCourses, Map<Integer, List<Integer>> preMap) {


        if (curr == head && count != 1) {
            return true;
        }

        if (count > numCourses) {
            return false;
        }

        List<Integer> preList = preMap.get(curr);
        if (preList != null && preList.size() != 0) {
            for (Integer pre : preList) {
                boolean dfs = dfs(pre, head, count + 1, numCourses, preMap);
                if (dfs) {
                    return true;
                }
            }
        }

        return false;
    }




    List<List<Integer>> edges;
    int [] visited;
    boolean valid = true;
    /**
     * dfs
     */
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        edges = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            edges.add(new ArrayList<>());
        }

        for (int[] p : prerequisites) {
            // 先学完 p[1] 才能学 p[0]
            edges.get(p[1]).add(p[0]);
        }

        visited = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            if (!valid) {
                break;
            }
            // 当前节点还未被搜索
            if (visited[i] == 0) {
                dfs(i);
            }
        }

        return valid;
    }

    private void dfs(int i) {
        // 标记未正在搜索中
        visited[i] = 1;

        for (Integer j : edges.get(i)) {
            if (visited[j] == 0) {
                // 指向的学科未搜索过，则继续dfs（继续学下一门）
                dfs(j);
                if (!valid) {
                    return;
                }
            }else if (visited[j] == 1) {
                // 此节点被其他搜索中，代表有环
                valid = false;
                return;
            }
        }

        // 标记 当前节点完成深搜
        visited[i] = 2;
    }

    public static void main(String[] args) {
        L53_207 sol = new L53_207();
//        System.out.println(sol.canFinish(2, new int[][]{{1, 0}}));
//        System.out.println(sol.canFinish(2, new int[][]{{1, 0}, {0, 1}}));
//        System.out.println(sol.canFinish(2, new int[][]{{1, 0}, {1, 2}, {0, 1}}));
        System.out.println(sol.canFinish(2, new int[][]{{2, 0}, {1, 0}, {3, 1}, {3, 2}, {1, 3}}));
    }
}
