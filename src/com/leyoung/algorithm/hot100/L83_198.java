package com.leyoung.algorithm.hot100;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L83_198 {

    public int rob(int[] nums) {
        int len = nums.length;
        if (len == 1) {
            return nums[0];
        }

        if (len == 2) {
            return Math.max(nums[0], nums[1]);
        }

        int[] dp = new int[len + 1];
        dp[0] = 0;
        dp[1] = nums[0];


        // 偷n间房最大的问题，由偷i间房最大的子问题组成 比如，偷 k 间房最大金额，就要在 偷 k-1  和  偷 k - 2 + num[i -1] 之间取最大
        // 由此得到公式  dp[i] = max(dp[i],dp[i - 2] + num[i - 1])
        // dp[i] 的值就是 偷i间房能偷到的最大钱数

        // 子问题：
        // f(k) = 偷 [0..k) 房间中的最大金额

        // f(0) = 0
        // f(1) = nums[0]
        // f(k) = max{ rob(k-1), nums[k-1] + rob(k-2) }
        for (int i = 2; i < len + 1; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i - 1]);
//            result = Math.max(dp[i], result);

        }
        return dp[len];
    }


    /**
     * 空间优化
     * 最后一步计算 f(n) 的时候，实际上只用到了 f(n−1) 和 f(n−2) 的结果。n−3 之前的子问题，实际上早就已经用不到了。那么，我们可以只用两个变量保存两个子问题的结果，就可以依次计算出所有的子问题。
     */
    public int rob2(int[] nums) {
        // 子问题：
        // f(k) = 偷 [0..k) 房间中的最大金额

        // f(0) = 0
        // f(1) = nums[0]
        // f(k) = max{ rob(k-1), nums[k-1] + rob(k-2) }

        int prev = 0;
        int curr = 0;
        for (int num : nums) {
            // 循环开始时，curr 表示 dp[k-1]，prev 表示 dp[k-2]
            // dp[k] = max{ dp[k-1], dp[k-2] + i }
            int tmp = Math.max(curr,prev + num);
            prev = curr;
            curr = tmp;
        }
        // 循环结束时，curr 表示 dp[k]，prev 表示 dp[k-1]

        return curr;
    }

    public static void main(String[] args) {
        L83_198 sol = new L83_198();
        System.out.println(sol.rob(new int[]{1, 2, 3, 1})); // 4
        System.out.println(sol.rob(new int[]{2, 7, 9, 3, 1}));// 12
    }
}
