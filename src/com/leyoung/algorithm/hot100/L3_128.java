package com.leyoung.algorithm.hot100;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/22
 */
public class L3_128 {

    public int longestConsecutive(int[] nums) {
        Set<Integer> exist = new HashSet<>();
        for (int num : nums) {
            exist.add(num);
        }


        int result = 0;
        for (int num : exist) {
            // 如果前面还有数，就不能作为 排头兵
            if (!exist.contains(num - 1)) {
                int currentNum = num;
                int currLen = 1;
                while (exist.contains(currentNum + 1)) {
                    currentNum += 1;
                    currLen += 1;
                }
                result = Math.max(result, currLen);
            }

        }

        return result;
    }

    public int longestConsecutive2(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Set<Integer> exist = new TreeSet<>();
        for (int num : nums) {
            exist.add(num);
        }


        int result = 0;

        int left = 0;
        int right = 1;
        Integer[] array = exist.toArray(new Integer[0]);

        while (right < array.length) {
            if (array[right] - array[right - 1] != 1) {
                result = Math.max(result, right - left);
                left = right;
            }
            right++;
        }

        result = Math.max(result, right - left);

        return result;
    }

    public static void main(String[] args) {
        L3_128 sol = new L3_128();
//        System.out.println(sol.longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}));
//        System.out.println(sol.longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}));
//        System.out.println(sol.longestConsecutive(new int[]{1, 2, 6, 7, 8}));

        System.out.println(sol.longestConsecutive2(new int[]{100, 4, 200, 1, 3, 2}));
        System.out.println(sol.longestConsecutive2(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}));
        System.out.println(sol.longestConsecutive2(new int[]{1, 2, 6, 7, 8}));


    }
}
