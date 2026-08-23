package com.leyoung.algorithm.hot100;

import java.util.HashMap;
import java.util.Map;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L7_3 {

    /**
     * 双指针
     */
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() <= 1) {
            return s.length();
        }
        int len = s.length();

        // 存放字符上一次的位置
        Map<Character, Integer> preIdxMap = new HashMap<>();
        int ans = 0;
        int left = -1;
        for (int right = 0; right < len; right++) {
            char currC = s.charAt(right);
            // 字符已经存在，中间就是不重复字符的长度
            if (preIdxMap.containsKey(currC)) {
                // 该字符指针指向上一个位置
                left = Math.max(left, preIdxMap.get(currC));
            }
            ans = Math.max(ans, right - left);
            preIdxMap.put(currC, right);
        }

        return ans;
    }


    public static void main(String[] args) {
        L7_3 sol = new L7_3();
//        System.out.println(sol.lengthOfLongestSubstring("abcabcbb"));
        System.out.println(sol.lengthOfLongestSubstring("mq"));
    }
}
