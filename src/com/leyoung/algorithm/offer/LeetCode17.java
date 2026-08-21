package com.leyoung.algorithm.offer;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode17 {

    public String minWindow(String s, String t) {

        Map<Character, Integer> tCountMap = new HashMap<>();
        Map<Character, Integer> windowMap = new HashMap<>();

        for (char c : t.toCharArray()) {
            tCountMap.put(c, tCountMap.getOrDefault(c, 0) + 1);
        }

        int minLen = Integer.MAX_VALUE;
        int sLen = s.length();
        int left = 0,right = 0;
        int start = 0;

        while (right < sLen) {

            char charRight = s.charAt(right);
            if (tCountMap.containsKey(charRight)) {
                windowMap.put(charRight, windowMap.getOrDefault(charRight, 0) + 1);
            }

            while (canMoveLeft(windowMap, tCountMap) && left <= right) {
                char charLeft = s.charAt(left);

                if (tCountMap.containsKey(charLeft)) {
                    windowMap.put(charLeft, windowMap.getOrDefault(charLeft, 0) - 1);
                }

                if (minLen > right + 1 - left) {
                    minLen = right + 1 - left;
                    start = left;
                }

                left++;
            }
            right++;
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }

    private boolean canMoveLeft(Map<Character, Integer> windowMap,
                                Map<Character, Integer> tCountMap) {

        for (Map.Entry<Character, Integer> t : tCountMap.entrySet()) {
            if (t.getValue() > windowMap.getOrDefault(t.getKey(),0)) {
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args) {
        LeetCode17 sol = new LeetCode17();
        System.out.println(sol.minWindow("ADOBECODEBANC", "ABC")); // BANC
        System.out.println(sol.minWindow("ab", "b")); // b
        System.out.println(sol.minWindow("aa", "a")); // a
    }
}
