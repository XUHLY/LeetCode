package com.leyoung.algorithm.hot100;

class L77_121 {
    /**
     * 贪心
     * 想要获得最大利润，就得在最低点买入，然后再之后的最高点卖出
     */
    public int maxProfit(int[] prices) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        // 正序遍历，当天计算与历史最低价的利润，再与记录的利润最大值比较
        for (int i = 0; i < prices.length; i++) {
            minPrice = Math.min(prices[i], minPrice);
            if (prices[i] > minPrice) {
                maxProfit = Math.max(maxProfit, prices[i] - minPrice);
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        L77_121 sol = new L77_121();
        System.out.println(sol.maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
        System.out.println(sol.maxProfit(new int[]{7, 6, 4, 3, 1}));
        System.out.println(sol.maxProfit(new int[]{2, 100, 1, 5, 6, 4, 3}));
    }
}