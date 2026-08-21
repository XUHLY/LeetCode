package com.leyoung.algorithm.offer;

import java.util.HashMap;
import java.util.Map;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode34_953 {

    public boolean isAlienSorted(String[] words, String order) {
        // 字典映射，  外星文字典映射英语字母字典
        Map<Character, Character> map = new HashMap<>();
        for (int i = 0; i < order.length(); i++) {
            map.put(order.charAt(i), (char) ('a' + i));
        }

        //
        String tmp = "0";

        for (String word : words) {

            StringBuilder convert = new StringBuilder();
            for (char c : word.toCharArray()) {
                convert.append(map.get(c));
            }

            if (convert.toString().compareTo(tmp) < 0) {
                return false;
            }

            tmp = convert.toString();

        }
        return true;
    }


    public static void main(String[] args) {
        LeetCode34_953 sol = new LeetCode34_953();
        System.out.println(sol.isAlienSorted(new String[]{"hello", "leetcode"}, "hlabcdefgijkmnopqrstuvwxyz")); // true
        System.out.println(sol.isAlienSorted(new String[]{"word", "world", "row"}, "worldabcefghijkmnpqstuvxyz"));
        //false
    }
}
