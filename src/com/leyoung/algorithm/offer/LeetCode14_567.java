package com.leyoung.algorithm.offer;

import java.util.HashMap;
import java.util.Map;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode14_567 {

    public boolean checkInclusion1(String s1, String s2) {

        Map<Character, Integer> s1Map = new HashMap<>();
        // 子串用map记录字符次数
        for (char c : s1.toCharArray()) {
            s1Map.put(c, s1Map.getOrDefault(c, 0) + 1);
        }



        Map<Character, Integer> tmpMap = new HashMap<>();
        int left = 0, right = 0;


        for (; right < s2.length(); right++) {
            tmpMap.put(s2.charAt(right), tmpMap.getOrDefault(s2.charAt(right), 0) + 1);

            // 收缩至 s1长度的 的窗口范围，移除窗口左边的字符记录
            while (left <= right - s1.length()) {
                char c = s2.charAt(left);
                tmpMap.put(c, tmpMap.getOrDefault(c, 0) - 1);
                if (tmpMap.getOrDefault(c, 0) <= 0) {
                    tmpMap.remove(c);
                }

                left++;
            }
            if (s1Map.equals(tmpMap)) {
                return true;
            }
        }

        return false;
    }

    public boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) {
            return false;
        }

        Map<Character, Integer> s1Map = new HashMap<>();
        // 子串用map记录字符次数
        for (char c : s1.toCharArray()) {
            s1Map.put(c, s1Map.getOrDefault(c, 0) + 1);
        }



        Map<Character, Integer> tmpMap = new HashMap<>();

        // 初始化窗口记录
        for (int i = 0; i < s1.length(); i++) {
            tmpMap.put(s2.charAt(i), tmpMap.getOrDefault(s2.charAt(i), 0) + 1);
        }

        if (tmpMap.equals(s1Map)) {
            return true;
        }

        for (int right = s1.length(); right < s2.length(); right++) {

            // 移除 s1 长度窗口左边的字符次数
            char removeChar = s2.charAt(right - s1.length());

            tmpMap.put(removeChar, tmpMap.getOrDefault(removeChar,0) - 1);
            if (tmpMap.get(removeChar) <= 0) {
                tmpMap.remove(removeChar);
            }

            tmpMap.put(s2.charAt(right), tmpMap.getOrDefault(s2.charAt(right), 0) + 1);

            if (s1Map.equals(tmpMap)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        LeetCode14_567 sol = new LeetCode14_567();
        System.out.println(sol.checkInclusion("a", "ab")); // True
        System.out.println(sol.checkInclusion("ab", "eidbaooo")); // True
        System.out.println(sol.checkInclusion("ab", "eidboaoo")); // True
    }
}
