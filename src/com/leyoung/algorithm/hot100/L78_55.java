package com.leyoung.algorithm.hot100;

class L78_55 {

    /**
     * 每走一格消耗一格电量，每个地方都有不同电量的电池，
     * 如果这个地方的电池的电量比自己的电池的电量高，就可以换电池，
     * 这样能保证每次带的电量都是最大的。
     */
    public boolean canJump(int[] nums) {
        // 当前剩余的步数
        int steps = 0;
        int len = nums.length;

        for (int i = 0; i < len; i++) {
            steps--;
            // 剩余可用步数与当前步数取最大值
            steps = Math.max(steps, nums[i]);

            if (steps == 0 && i != len - 1) {
                // 步数消耗殆尽，且未走到终点
                return false;
            }
        }
        return true;
    }

    /**
     * 贪心
     * 遍历每一步能到达的最远位置，只要覆盖终点就能完成
     */
    public boolean canJump2(int[] nums) {
        int len = nums.length;
        int jumpIndex = 0;
        for (int i = 0; i < len; i++) {
            if (i <= jumpIndex) {
                // 到达每一步，都判断能跳的最远的方案 是否超过最后一个元素索引
                jumpIndex = Math.max(jumpIndex, nums[i] + i);
                if (jumpIndex >= len - 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        L78_55 sol = new L78_55();
        System.out.println(sol.canJump(new int[]{2, 3, 1, 1, 4}));
        System.out.println(sol.canJump(new int[]{3, 2, 1, 0, 4}));
        System.out.println(sol.canJump(new int[]{0, 1}));

        System.out.println(sol.canJump2(new int[]{2, 3, 1, 1, 4}));
        System.out.println(sol.canJump2(new int[]{3, 2, 1, 0, 4}));
        System.out.println(sol.canJump2(new int[]{0, 1}));
    }
}