package com.leyoung.algorithm.offer;

import java.util.Arrays;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode18_125 {

    public boolean isPalindrome(String s) {

        StringBuilder a = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetterOrDigit(s.charAt(i))) {
                a.append(s.charAt(i));
            }
        }

        s = a.toString().toLowerCase();

        int left = 0;
        int right = s.length() - 1;

        while (left <= right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }



    private boolean isDigitOrLetter(char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }

    public static void main(String[] args) {
        LeetCode18_125 sol = new LeetCode18_125();
        System.out.println(sol.isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(sol.isPalindrome("race a car")); // false
    }
}
