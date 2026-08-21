package com.leyoung.algorithm.offer;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode1_29 {


    /**
     * 给定两个整数 a 和 b ，求它们的除法的商 a/b ，要求不得使用乘号 '*'、除号 '/' 以及求余符号 '%' 。
     * <p>
     * <p>
     * <p>
     * 注意：
     * <p>
     * 整数除法的结果应当截去（truncate）其小数部分，例如：truncate(8.345) = 8 以及 truncate(-2.7335) = -2
     * 假设我们的环境只能存储 32 位有符号整数，其数值范围是 [−231, 231−1]。本题中，如果除法结果溢出，则返回 231 − 1
     * <p>
     * <p>
     * 示例 1：
     * <p>
     * 输入：a = 15, b = 2
     * 输出：7
     * 解释：15/2 = truncate(7.5) = 7
     * 示例 2：
     * <p>
     * 输入：a = 7, b = -3
     * 输出：-2
     * 解释：7/-3 = truncate(-2.33333..) = -2
     * 示例 3：
     * <p>
     * 输入：a = 0, b = 1
     * 输出：0
     * 示例 4：
     * <p>
     * 输入：a = 1, b = 1
     * 输出：1
     * <p>
     * <p>
     * 提示:
     * <p>
     * -231 <= a, b <= 231 - 1
     * b != 0
     *
     */


    public int divide(int a, int b) {
        // 32位有符号整数边界常量
        final int INT_MIN = Integer.MIN_VALUE;  // -2147483648
        final int INT_MAX = Integer.MAX_VALUE;  // 2147483647

        /*
         * 特殊溢出情况
         * -2147483648 / -1 = 2147483648，超过int最大值2147483647
         * 题目规定这种情况直接返回 INT_MAX
         */
        if (a == INT_MIN && b == -1) {
            return INT_MAX;
        }

        /*
         * 判断最终结果正负
         * 异或 ^：两个布尔值不同时为true
         * 被除数和除数一正一负 → 结果为负数
         */
        boolean negative = (a < 0) ^ (b < 0);

        /*
         * 统一转换成负数进行运算
         * 原因：INT_MIN(-2147483648) 取正数会溢出，无法直接转为正数
         * 全部变成负数，规避边界溢出问题
         */
        a = a > 0 ? -a : a;
        b = b > 0 ? -b : b;

        // 保存最终商的绝对值
        int res = 0;

        /*
         * 此时 a 和 b 都是负数
         * 负数比较：-15 <= -2 成立，代表还能继续减除数
         */
        while (a <= b) {
            // cnt：当前这一轮除数对应的倍数
            int cnt = 1;
            // divisor：不断倍增的除数
            int divisor = b;

            /*
             * 内层循环：除数倍增（等价于 *2，用移位实现）
             * 条件1 divisor >= INT_MIN >> 1：
             *   防止 divisor << 1 向左移位后超出int下限发生溢出
             * 条件2 a <= (divisor << 1)：
             *   被除数还足够减去两倍的除数，可以继续放大除数
             */
            while (divisor >= INT_MIN >> 1 && a <= (divisor << 1)) {
                divisor <<= 1;  // 除数 *= 2
                cnt <<= 1;      // 倍数 *= 2
            }

            // 被除数减去倍增后的除数
            a -= divisor;
            // 累加倍数
            res += cnt;
        }

        // 根据正负标志，返回带符号结果
        return negative ? -res : res;
    }

    /**
     * 暴力解法  方便理解
     * @param a
     * @param b
     * @return
     */
    public int divide1(int a, int b) {

        // 唯一溢出情况
        if (a == Integer.MIN_VALUE && b == -1) {
            return Integer.MAX_VALUE;
        }

        // 判断结果正负：异或，一正一负为true
        boolean negative = (a < 0) ^ (b < 0);

        // 全部转为负数，防止溢出
        a = a > 0 ? -a : a;
        b = b > 0 ? -b : b;

        int result = 0;
        while (a <= b) {
            a = a - b;
            result++;
        }

        return negative ? -result : result;

    }

    // 测试
    public static void main(String[] args) {
        LeetCode1_29 sol = new LeetCode1_29();
        System.out.println(sol.divide(15, 2));    // 7
        System.out.println(sol.divide(7, -3));    // -2
        System.out.println(sol.divide(0, 1));      // 0
        System.out.println(sol.divide(1, 1));      // 1
        System.out.println(sol.divide(-2147483648, -1)); // 2147483647
    }
}
