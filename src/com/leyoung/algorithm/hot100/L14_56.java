package com.leyoung.algorithm.hot100;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class L14_56 {
    public int[][] merge1(int[][] intervals) {

        // 按第一个元素排序
        Arrays.sort(intervals, Comparator.comparingInt(o -> o[0]));
        int len = intervals.length;
        int[][] merge = new int[len][2];
        int preMergeIdx = 0;
        for (int i = 0; i < len; i++) {
            int[] interval = intervals[i];
            if (i == 0) {
                merge[i][0] = interval[0];
                merge[i][1] = interval[1];
                continue;
            }

            int[] preMerge = merge[preMergeIdx];

            if (interval[0] <= preMerge[1]) {
                preMerge[1] = Math.max(preMerge[1], interval[1]);
            } else {
                preMergeIdx++;
                merge[preMergeIdx][0] = interval[0];
                merge[preMergeIdx][1] = interval[1];
            }
        }

        return Arrays.copyOfRange(merge, 0, preMergeIdx + 1);
    }


    public int[][] merge(int[][] intervals) {

        // 按第一个元素排序
        Arrays.sort(intervals, Comparator.comparingInt(o -> o[0]));
        int len = intervals.length;

        List<int[]> merge = new ArrayList<>();

        for (int i = 0; i < len; i++) {
            int[] interval = intervals[i];
            int left = interval[0];
            int right = interval[1];
            int lastIndex = merge.size() - 1;

            if (merge.size() == 0 || merge.get(lastIndex)[1] < left) {
                merge.add(new int[]{left, right});
            } else {
                merge.get(lastIndex)[1] = Math.max(merge.get(lastIndex)[1], right);
            }
        }

        return merge.toArray(new int[merge.size()][2]);
    }

    public static void main(String[] args) {
        L14_56 sol = new L14_56();
        System.out.println(Arrays.deepToString(sol.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}})));
    }
}