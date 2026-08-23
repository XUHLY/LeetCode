package com.leyoung.algorithm.hot100;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/22
 */
public class L2_49 {

    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) {
            return Collections.emptyList();
        }

        Map<String, List<String>> map = Arrays.stream(strs)
                .collect(Collectors.groupingBy(e -> {
                    char[] charArray = e.toCharArray();
                    Arrays.sort(charArray);
                    return Arrays.toString(charArray);
                }));
        return new ArrayList<>(map.values());
    }


    public List<List<String>> groupAnagrams2(String[] strs) {
        if (strs == null || strs.length == 0) {
            return Collections.emptyList();
        }

        Map<Map<Character, Integer>, List<String>> map = new HashMap<>();


        for (String str : strs) {
            Map<Character, Integer> curr = new HashMap<>();
            for (char c : str.toCharArray()) {
                curr.put(c, curr.getOrDefault(c, 0) + 1);
            }

            List<String> list = map.get(curr) == null ? new ArrayList<>() : map.get(curr);
            list.add(str);
            map.put(curr, list);
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        L2_49 sol = new L2_49();
//        System.out.println(sol.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
        System.out.println(sol.groupAnagrams2(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
    }
}
