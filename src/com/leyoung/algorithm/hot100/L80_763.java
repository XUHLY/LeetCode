package com.leyoung.algorithm.hot100;

import java.util.ArrayList;
import java.util.List;

class L80_763 {

    public List<Integer> partitionLabels(String s) {

        // 1.预处理：记录每个字母最后一次出现的位置
        int[] dicts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            dicts[s.charAt(i) - 'a'] = i;
        }

        List<Integer> result = new ArrayList<>();
        int maxIdx = 0;
        int currLength = 0;
        // 2.贪心划分：遍历字符串，维护当前片段的"最远结束位置"，当到达这个位置时切分
        for (int i = 0; i < s.length(); i++) {
            maxIdx = Math.max(maxIdx, dicts[s.charAt(i) - 'a']);
            currLength++;
            // 到达当前片段的最远位置，切分
            if (i == maxIdx) {
                result.add(currLength);
                currLength = 0;
            }

        }
        return result;
    }

    public static void main(String[] args) {
        L80_763 sol = new L80_763();
        System.out.println(sol.partitionLabels("ababcbacadefegdehijhklij")); // [9,7,8]
    }
}