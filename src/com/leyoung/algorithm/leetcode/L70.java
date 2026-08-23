package com.leyoung.algorithm.leetcode;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L70 {

    public int climbStairs(int n) {

        if (n < 3) {
            return n;
        }

        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 2;

        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }


    public int climbStairs2(int n) {
        int p = 0, q = 0, r = 1;
        for (int i = 1; i <= n; ++i) {
            p = q;
            q = r;
            r = p + q;
        }
        return r;
    }


    public static void main(String[] args) {
        L70 l20 = new L70();
        System.out.println(l20.climbStairs(2));
        System.out.println(l20.climbStairs(3));
        System.out.println(l20.climbStairs(45));
    }
}
