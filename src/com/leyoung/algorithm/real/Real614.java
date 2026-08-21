package com.leyoung.algorithm.real;

/**
 * @author huangliyang
 * @description 题目内容
 * 云南的菌子加工厂要加工一批野生菌，所有菌子同时进厂。由于菌子新鲜度随时间流失，价值不断衰减。工厂不能同时加工菌子，只能逐个串行加工，
 * 正在加工的菌子价值不再衰减，加工完毕立即售卖。
 * 已知每个菌子的初始市场价值和新鲜度衰减速度，菌子的实际价值等于初始价值减去衰减速度乘以从进入工厂到开始加工的等待时间。在给定时间内，
 * 合理安排加工顺序，使得加工完成的菌子总价值最大化。
 * 每个菌子的加工时间固定为 5 小时，加工所有菌子的总耗时不能超过给定的总加工时间。若菌子的实际价值衰减至零或负值，则不能再售卖，也不需要参与加工。
 * <p>
 * 输入描述
 * 第一行输入两个整数 count 和 total，count 表示菌子数量，范围为 1 到 15；total 表示可用总加工时间，范围为 5 到 75，单位为小时。
 * 第二行输入 count 个整数 values，values[i] 表示第 i 个菌子的初始市场价值。
 * 第三行输入 count 个整数 decays，decays[i] 表示第 i 个菌子的衰减速度。
 * 输出描述
 * 输出一个整数，表示在给定时间内能加工完成的菌子的最大总价值。
 * <p>
 * 样例 1
 * 输入：
 * 3 15
 * 10 8 6
 * 0 0 0
 * 输出：
 * 24
 * 说明：
 * 总加工时间足够加工全部 3 个菌子，且无衰减，总价值为 24。
 * 样例 2
 * 输入：
 * 3 20
 * 20 10 15
 * 3 1 2
 * 输出：
 * 25
 * 说明：
 * 先加工价值 20 衰减 3 的菌子，再加工价值 15 衰减 2 的菌子，总价值为 25；第三个菌子等待后价值为 0，不再加工。
 * @date 2026/8/18
 */
public class Real614 {


    public int maxTotal(int[] ct, int[] values, int[] decays) {

        // 总时间
        int total = ct[1];
        // 菌子数
        int count = ct[0];

        // 计算能完成加工的最大菌子数
        int realCount = Math.min(count, total / 5);

        int maxVal = 0;
        for (int i = 0; i < realCount; i++) {
            int currVal = values[i];

            int calCount = 0;
            int j = 0;
            while (calCount < realCount - 1) {
                // 如果遇到自己，跳过
                if (j == i) {
                    j++;
                    continue;
                }
                calCount++;

                int val = values[j] - (calCount * 5 * decays[j]);
                // 菌子价值未衰减为0
                if (val > 0) {
                    currVal += val;
                }
                j++;
            }

            maxVal = Math.max(currVal, maxVal);
        }

        return maxVal;
    }

    public Long maxTotal2(int[] ct, int[] values, int[] decays) {
        // 总时间
        int total = ct[1];
        // 菌子数
        int count = ct[0];


        int size = 1 << count;
        long[] dp = new long[size];
        // 初始化为极小值
        for (int i = 0; i < size; i++) {
            dp[i] = Long.MIN_VALUE;
        }
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }
            // 当前mask已经选了k个菌
            int k = Integer.bitCount(mask);
            // 尝试选每一个没被选过的菌j
            for (int j = 0; j < count; j++) {
                if ((mask & (1 << j)) != 0) {
                    continue;
                }
                long wait = 5L * k;
                long realVal = values[j] - decays[j] * wait;
                if (realVal <= 0) {
                    continue;
                }
                int newMask = mask | (1 << j);
                if (dp[newMask] < dp[mask] + realVal) {
                    dp[newMask] = dp[mask] + realVal;
                }
            }
        }

        long maxAns = 0;
        for (int mask = 0; mask < size; mask++) {
            int k = Integer.bitCount(mask);
            if (5L * k <= total) {
                if (dp[mask] > maxAns) {
                    maxAns = dp[mask];
                }
            }
        }
        return maxAns;
    }

    public static void main(String[] args) {
        Real614 real614 = new Real614();
        System.out.println(real614.maxTotal2(new int[]{3, 15}, new int[]{10, 8, 6}, new int[]{0, 0, 0})); // 24
        System.out.println(real614.maxTotal2(new int[]{3, 20}, new int[]{20, 10, 15}, new int[]{3, 1, 2})); // 25
    }
}
