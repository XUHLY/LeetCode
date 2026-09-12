package com.leyoung.algorithm.hot100;

class L79_45 {

    public int jump(int[] nums) {
        int len = nums.length;
        int maxJumpIndex = 0;
        int end = 0;
        int step = 0;

        for (int i = 0; i < len - 1; i++) {
            // 全局能跳到最远的地方
            maxJumpIndex = Math.max(maxJumpIndex, nums[i] + i);
            // 到达上一个最远地方，意味着得向前走一步了，然后更新end 为最新的最远位置
            if (i == end) {
                step++;
                end = maxJumpIndex;
            }
        }
        return step;
    }

    public static void main(String[] args) {
        L79_45 sol = new L79_45();
        System.out.println(sol.jump(new int[]{2, 3, 1, 1, 4})); // 2
        System.out.println(sol.jump(new int[]{2, 3, 0, 1, 4})); // 2
        System.out.println(sol.jump(new int[]{1, 2, 1, 1, 1})); // 3
    }
}