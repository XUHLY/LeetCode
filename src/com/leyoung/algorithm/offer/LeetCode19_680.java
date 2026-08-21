package com.leyoung.algorithm.offer;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode19_680 {

    public boolean validPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                // 如果发现不等字符，左边右移（左边删一个）或 右边左移一位（右边删一位） 有一个是回文，代表可以
                boolean leftB = valid(left + 1, right, s);
                boolean rightB = valid(left, right - 1, s);
                return leftB || rightB;
            }
            left++;
            right--;
        }
        return true;
    }

    private boolean valid(int left, int right, String s) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }


    public static void main(String[] args) {
        LeetCode19_680 sol = new LeetCode19_680();
        System.out.println(sol.validPalindrome("aba")); // true
        System.out.println(sol.validPalindrome("abca")); // true
        System.out.println(sol.validPalindrome("abc")); // false
    }
}
