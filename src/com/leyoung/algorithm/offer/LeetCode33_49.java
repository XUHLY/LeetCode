package com.leyoung.algorithm.offer;

import java.util.*;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode33_49 {

    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> a = new HashMap<>();
        for (String str : strs) {
            char[] strA = str.toCharArray();
            Arrays.sort(strA);
            String sortedStr = Arrays.toString(strA);
            List<String> exist = a.getOrDefault(sortedStr, new ArrayList<>());
            exist.add(str);
            a.put(sortedStr,exist);
        }

      /*  List<List<String>> result = new ArrayList<>();
        for (List<String> list : a.values()) {
            result.add(list);
        }*/
        return new ArrayList<>(a.values());
    }


    public static void main(String[] args) {
        LeetCode33_49 sol = new LeetCode33_49();
        System.out.println(sol.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"})); // true
    }
}
