package com.leyoung.up;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/23
 */
public class H2 {

    /**
     * 代码中的类名、方法名、参数名已经指定，请勿修改，直接返回方法规定的值即可
     * 暴力  机试节解答版本
     *
     * @param n      int整型
     * @param limit  int整型
     * @param prices int整型ArrayList
     * @return int整型
     */
    public int Solve1(int n, int limit, ArrayList<Integer> prices) {
        // write code here

        int winTotal;
        int minLen = Integer.MAX_VALUE;
        int len = prices.size();
        for (int i = 0; i < len; i++) {
            winTotal = prices.get(i);
            if (winTotal > limit) {
                continue;
            }
            for (int j = i + 1; j < len; j++) {
                Integer pJ = prices.get(j);
                if (pJ > limit) {
                    break;
                }
                winTotal += pJ;
                if (winTotal > limit) {
                    minLen = Math.min(minLen, j - i + 1);
                    break;
                }
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }


    /**
     * 滑动窗口   机试解答版本
     */
    public int Solve(int n, int limit, ArrayList<Integer> prices) {
        // write code here

        int winTotal = 0;
        int minLen = Integer.MAX_VALUE;
        int len = prices.size();

        int left = 0;
        for (int right = 0; right < len; right++) {
            if (prices.get(right) > limit) {
                winTotal = 0;
                left = right + 1;
                continue;
            }
            winTotal += prices.get(right);

            if (winTotal > limit) {
                minLen = Math.min(minLen, right - left + 1);
            }

            while (winTotal > limit) {
                winTotal -= prices.get(left);
                left++;
                if (winTotal > limit) {
                    minLen = Math.min(minLen, right - left + 1);
                }
            }


        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }


    /**
     * 滑动窗口  时候优化版本
     */
    public int Solve2(int n, int limit, ArrayList<Integer> prices) {
        int winTotal = 0;
        int minLen = Integer.MAX_VALUE;
        int len = prices.size();
        int left = 0;
        for (int right = 0; right < len; right++) {
            if (prices.get(right) > limit) {
                winTotal = 0;
                left = right + 1;
                continue;
            }
            winTotal += prices.get(right);

            while (winTotal > limit) {
                minLen = Math.min(minLen, right - left + 1);
                winTotal -= prices.get(left);
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    /**
     * 前缀和 + 二分
     */
    public int Solve3(int n, int limit, ArrayList<Integer> prices) {
        int minLen = Integer.MAX_VALUE;
        int len = prices.size();
        int segStart = 0;

        while (segStart < len) {
            while (segStart < len && prices.get(segStart) > limit) {
                segStart++;
            }
            if (segStart >= len) break;

            int segEnd = segStart;
            ArrayList<Integer> seg = new ArrayList<>();
            while (segEnd < len && prices.get(segEnd) <= limit) {
                seg.add(prices.get(segEnd));
                segEnd++;
            }

            //暴力枚举子数组起点
            int segSize = seg.size();
            for (int i = 0; i < segSize; i++) {
                int sum = 0;
                for (int j = i; j < segSize; j++) {
                    sum += seg.get(j);
                    if (sum > limit) {
                        minLen = Math.min(minLen, j - i + 1);
                        break; //正数，后面只会更大，直接break
                    }
                }
            }
            segStart = segEnd;
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    public static void main(String[] args) {
        H2 h1 = new H2();
        System.out.println(h1.Solve(6, 7, new ArrayList<>(Arrays.asList(2, 3, 1, 2, 4, 3)))); //3
        System.out.println(h1.Solve(3, 11, new ArrayList<>(Arrays.asList(1, 2, 3)))); // 0

        System.out.println(h1.Solve2(6, 7, new ArrayList<>(Arrays.asList(2, 3, 1, 2, 4, 3)))); //3
        System.out.println(h1.Solve2(3, 11, new ArrayList<>(Arrays.asList(1, 2, 3)))); // 0
    }

}
