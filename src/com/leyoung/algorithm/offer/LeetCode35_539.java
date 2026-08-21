package com.leyoung.algorithm.offer;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode35_539 {

    public int findMinDifference(List<String> timePoints) {
        // 鸽巢理论  若时间数大于1440 则必定有相同时间  直接返回
        if (timePoints.size() > 24 * 60) {
            return 0;
        }
        // 先升序
        Collections.sort(timePoints);

        // 找出最小分钟数差值
        int min = Integer.MAX_VALUE;
        for (int i = 1; i < timePoints.size(); i++) {
            min = Math.min(min, getMinutes(timePoints.get(i)) - getMinutes(timePoints.get(i - 1)));
        }

        // 首尾差值 与最小比较
        return Math.min(min,
                (getMinutes(timePoints.get(0)) + (24 * 60)) - getMinutes(timePoints.get(timePoints.size() - 1)));

    }

    public int findMinDifference2(List<String> timePoints) {
        // 鸽巢理论  若时间数大于1440 则必定有相同时间  直接返回
        if (timePoints.size() > 24 * 60) {
            return 0;
        }
        // 先升序
        Collections.sort(timePoints);

        // 找出最小分钟数差值
        int min = Integer.MAX_VALUE;
        int t0 = getMinutes(timePoints.get(0));
        int pre = t0;
        for (int i = 1; i < timePoints.size(); i++) {
            int minutes = getMinutes(timePoints.get(i));
            min = Math.min(min, minutes - pre);
            pre = minutes;
        }

        // 首尾差值 与最小比较
        return Math.min(min, t0 + (24 * 60) - pre);
    }

    int getMinutes(String time) {
        return ((time.charAt(0) - '0') * 10 + time.charAt(1) - '0') * 60 + (time.charAt(3) - '0') * 10 + time.charAt(4) - '0';
    }

    public static void main(String[] args) {
        LeetCode35_539 sol = new LeetCode35_539();
//        System.out.println(sol.findMinDifference(Arrays.asList("23:59", "00:00"))); // 1
//        System.out.println(sol.findMinDifference(Arrays.asList("00:00", "23:59", "00:00"))); // 0
        System.out.println(sol.findMinDifference2(Arrays.asList("23:59", "00:00"))); // 1
        System.out.println(sol.findMinDifference2(Arrays.asList("00:00", "23:59", "00:00"))); // 0
    }
}
