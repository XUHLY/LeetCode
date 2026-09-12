package com.leyoung.algorithm.hot100;

import java.util.*;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L57_17 {

    Map<Character, String> map = new HashMap<>();

    {
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");
    }


    /**
     * 回溯第一次完整AC，开心！！！
     */
    public List<String> letterCombinations(String digits) {

        if (digits.length() == 0) {
            return Collections.emptyList();
        }

        List<String> result = new ArrayList<>();
        StringBuilder tmp = new StringBuilder();
        back(0, digits, result, tmp);
        return result;
    }

    private void back(int curr, String digits, List<String> result, StringBuilder tmp) {
        if (curr == digits.length()) {
            result.add(tmp.toString());
            return;
        }

        String s = map.get(digits.charAt(curr));

        for (int i = 0; i < s.length(); i++) {
            char charAt = s.charAt(i);
            tmp.append(charAt);
            back(curr + 1, digits, result, tmp);
            tmp.deleteCharAt(tmp.length() - 1);
        }
    }


    public static void main(String[] args) {
        L57_17 sol = new L57_17();
        System.out.println(sol.letterCombinations("23"));
        System.out.println(sol.letterCombinations("2"));
    }
}
