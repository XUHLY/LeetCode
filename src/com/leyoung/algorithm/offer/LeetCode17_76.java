package com.leyoung.algorithm.offer;

import java.util.HashMap;
import java.util.Map;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode17_76 {

    public String minWindow(String s, String t) {

        Map<Character, Integer> tMap = new HashMap<>();
        for (char c : t.toCharArray()) {
            tMap.put(c, tMap.getOrDefault(c, 0) + 1);
        }

        Map<Character, Integer> existMap = new HashMap<>();
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            existMap.put(s.charAt(right), tMap.getOrDefault(s.charAt(right), 0) + 1);

        }

        return null;
    }

    public static void main(String[] args) {
        LeetCode17_76 sol = new LeetCode17_76();
        System.out.println(sol.minWindow("ADOBECODEBANC", "ABC")); // BANC
        System.out.println(sol.minWindow("a", "a")); // a
        System.out.println(sol.minWindow("a", "aa")); // ""
    }
}
