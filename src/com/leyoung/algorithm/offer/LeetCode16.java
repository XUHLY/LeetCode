package com.leyoung.algorithm.offer;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode16 {

    /**
     * 滑动窗口
     * @param s
     * @return
     */
    public int lengthOfLongestSubstring1(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        Set<Character> exist = new HashSet<>();


        int maxLen = 0;
        int right = -1;
        for (int left = 0; left < s.length(); left++) {

            if (left != 0) {
                exist.remove(s.charAt(left - 1));
            }

            while (right + 1 < s.length() && !exist.contains(s.charAt(right + 1))) {
                exist.add(s.charAt(right + 1));
                right++;
            }

            maxLen = Math.max(right - left + 1, maxLen);
        }

        return maxLen;
    }


    /**
     * 滑动窗口
     * @param s
     * @return
     */
    public int lengthOfLongestSubstring(String s) {
        int length = s.length();
        if (length == 0) {
            return 0;
        }

        int maxLen = 0;
        Map<Character, Integer> map = new HashMap<>();

        for (int left = 0, right = 0; right < length; right++) {
            if (map.containsKey(s.charAt(right))) {
                // 遇到重复字符  把左指针执行该字符出现的上一个位置
                left = Math.max(map.get(s.charAt(right)), left);
            }
            // 此时左右指针分别指向向的是同一个字符的  上一个位置 、当前位置，相减加一，就是中间无重复子串的长度
            maxLen = Math.max(right - left + 1, maxLen);
            map.put(s.charAt(right), right + 1);
        }

       /* for (int left = -1, right = 0; right < length; right++) {
            if (map.containsKey(s.charAt(right))) {
                // 遇到重复字符  把左指针执行该字符出现的上一个位置
                left = Math.max(map.get(s.charAt(right)), left);
            }
            // 此时左右指针分别指向向的是同一个字符的  上一个位置 、当前位置，相减加一，就是中间无重复子串的长度
            maxLen = Math.max(right - left, maxLen);
            map.put(s.charAt(right), right);
        }*/

        return maxLen;
    }

    public static void main(String[] args) {
        LeetCode16 sol = new LeetCode16();
        System.out.println(sol.lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(sol.lengthOfLongestSubstring("bbbbb")); // 1
        System.out.println(sol.lengthOfLongestSubstring("pwwkew")); // 3
    }
}
