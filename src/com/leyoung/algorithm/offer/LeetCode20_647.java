package com.leyoung.algorithm.offer;

/**
 * @author huangliyang
 * @description 给定一个字符串 s ，请计算这个字符串中有多少个回文子字符串。
 * <p>
 * 具有不同开始位置或结束位置的子串，即使是由相同的字符组成，也会被视作不同的子串。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：s = "abc"
 * 输出：3
 * 解释：三个回文子串: "a", "b", "c"
 * 示例 2：
 * <p>
 * 输入：s = "aaa"
 * 输出：6
 * 解释：6个回文子串: "a", "a", "a", "aa", "aa", "aaa"
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= s.length <= 1000
 * s 由小写英文字母组成
 * @date 2026/7/28
 */
public class LeetCode20_647 {

    int count = 0;

    /**
     * 解法2， 中心扩展法
     * <p>
     * 回文分两种：
     * 奇数长度：中心是一个点 i
     * 偶数长度：中心是两个相邻点 i, i+1
     * 遍历每个中心点，向左右扩散，每扩散一次合法就计数 + 1。
     */
    public int countSubstrings2(String s) {
        for (int i = 0; i < s.length(); i++) {
            expend(i, i, s);    // 奇数
            expend(i, i + 1, s);// 偶数
        }
        return count;
    }

    private void expend(int left, int right, String s) {

        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }

    }

    /**
     * 自己独立写出 效率不够好 但过了
     *
     * @param s
     * @return
     */
    public int countSubstrings(String s) {
        int count = 0;
        for (int left = 0; left < s.length(); left++) {
            int right = left;
            while (right < s.length()) {
                boolean valid = valid(left, right, s);
                if (valid) {
                    count++;
                }
                right++;
            }
        }
        return count;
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


    /**
     * 动态规划   还需要消化
     * @param s
     * @return
     */
    public int countSubstrings3(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        int count = 0;

        // 遍历子串长度
        for (int len = 1; len <= n; len++) {
            // 起始位置i
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (i == j) {
                    dp[i][j] = true;
                    count++;
                } else if (j == i + 1) {
                    dp[i][j] = s.charAt(i) == s.charAt(j);
                    if (dp[i][j]) count++;
                } else {
                    dp[i][j] = (s.charAt(i) == s.charAt(j)) && dp[i+1][j-1];
                    if (dp[i][j]) count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        LeetCode20_647 sol = new LeetCode20_647();
//        System.out.println(sol.countSubstrings("abc")); // 3 三个回文子串: "a", "b", "c"
//        System.out.println(sol.countSubstrings("aaa")); // 6 个回文子串: "a", "a", "a", "aa", "aa", "aaa"


        System.out.println(sol.countSubstrings2("abc")); // 3 三个回文子串: "a", "b", "c"
        System.out.println(sol.countSubstrings2("aaa")); // 6 个回文子串: "a", "a", "a", "aa", "aa", "aaa"
    }
}
