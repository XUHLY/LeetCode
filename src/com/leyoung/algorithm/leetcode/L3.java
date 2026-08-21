package com.leyoung.algorithm.leetcode;

import java.util.HashMap;
import java.util.Map;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L3 {


    public int lengthOfLongestSubstring(String s) {

        int len = s.length();

        if (len == 0) {
            return 0;
        }
        int maxLen = 0;

        // 记录某字符 上一次出现的位置
        Map<Character, Integer> preMap = new HashMap<>();

        int left = -1;
        for (int right = 0; right < len; right++) {
            if (preMap.containsKey(s.charAt(right))) {
                // 遇到重复字符  把左指针执行该字符出现的上一个位置
                left = Math.max(preMap.get(s.charAt(right)), left);
            }

            // 此时左右指针分别指向向的是同一个字符的  上一个位置 、当前位置，相减加一，就是中间无重复子串的长度
            maxLen = Math.max(right - left, maxLen);
            preMap.put(s.charAt(right), right);

        }

        return maxLen;
    }

    public static void main(String[] args) {
        L3 l20 = new L3();
        System.out.println(l20.lengthOfLongestSubstring("abcabcbb"));
        System.out.println(l20.lengthOfLongestSubstring("bbbbb"));
        System.out.println(l20.lengthOfLongestSubstring("pwwkew"));
    }
}
