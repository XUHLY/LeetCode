package com.leyoung.algorithm.offer;

import java.util.*;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode15_438 {

    public List<Integer> findAnagrams(String s, String p) {

        if (s.length() < p.length()) {
            return Collections.emptyList();
        }

        List<Integer> result = new ArrayList<>();

        Map<Character, Integer> mapP = new HashMap<>();

        for (char c : p.toCharArray()) {
            mapP.put(c, mapP.getOrDefault(c, 0) + 1);
        }

        Map<Character, Integer> mapW = new HashMap<>();
        // 初始化窗口记录
        for (int i = 0; i < p.length(); i++) {
            mapW.put(s.charAt(i), mapW.getOrDefault(s.charAt(i), 0) + 1);
        }

        if (mapW.equals(mapP)) {
            result.add(0);
        }

        for (int right = p.length(); right < s.length(); right++) {
            char removeChar = s.charAt(right - p.length());

            mapW.put(removeChar, mapW.get(removeChar) - 1);
            if (mapW.get(removeChar) <= 0) {
                mapW.remove(removeChar);
            }

            // 添加新的
            mapW.put(s.charAt(right), mapW.getOrDefault(s.charAt(right), 0) + 1);


            // 代表本轮匹配完成
            if (mapW.equals(mapP)) {
                result.add(right - p.length() + 1);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        LeetCode15_438 sol = new LeetCode15_438();
        System.out.println(sol.findAnagrams("cbaebabacd", "abc")); // [0,6]
    }
}
