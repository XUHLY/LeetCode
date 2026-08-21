package com.leyoung.algorithm.offer;

import java.util.Arrays;

/**
 *
 * 给定一个非负整数 n ，请计算 0 到 n 之间的每个数字的二进制表示中 1 的个数，并输出一个数组。
 * <p>
 * <p>
 * <p>
 * 示例 1:
 * <p>
 * 输入: n = 2
 * 输出: [0,1,1]
 * 解释:
 * 0 --> 0
 * 1 --> 1
 * 2 --> 10
 * 示例 2:
 * <p>
 * 输入: n = 5
 * 输出: [0,1,1,2,1,2]
 * 解释:
 * 0 --> 0
 * 1 --> 1
 * 2 --> 10
 * 3 --> 11
 * 4 --> 100
 * 5 --> 101
 * <p>
 * <p>
 * 说明 :
 * <p>
 * 0 <= n <= 105
 * <p>
 * <p>
 * 进阶:
 * <p>
 * 给出时间复杂度为 O(n*sizeof(integer)) 的解答非常容易。但你可以在线性时间 O(n) 内用一趟扫描做到吗？
 * 要求算法的空间复杂度为 O(n) 。
 * 你能进一步完善解法吗？要求在C++或任何其他语言中不使用任何内置函数（如 C++ 中的 __builtin_popcount ）来执行此操作。
 *
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode3_338 {


    public int[] countBits2(int n) {
        // dp数组：dp[i]代表数字i二进制中1的个数
        int[] dp = new int[n + 1];
        // dp[0]初始为0，数组默认值就是0，无需赋值

        // 从1遍历到n，一趟扫描 O(n)
        for (int i = 1; i <= n; i++) {
            // i >> 1 等价 i / 2，去掉最低位
            // i & 1 取出最低位，0或者1
            dp[i] = dp[i >> 1] + (i & 1);
        }
        return dp;
    }

    /**
     *
     * 自己解答
     * @param n
     * @return
     */
    public int[] countBits(int n) {

        int[] result = new int[n+1];
        for (int i = 0; i <= n && i < 100000; i++) {

            result[i] = result[i >> 1] + (i & 1);
        }
        return result;
    }

    // 测试入口
    public static void main(String[] args) {
        LeetCode3_338 solution = new LeetCode3_338();
        System.out.println(Arrays.toString(solution.countBits(2)));      // [0,1,1]
        System.out.println(Arrays.toString(solution.countBits(5))); // [0,1,1,2,1,2]
    }
}
