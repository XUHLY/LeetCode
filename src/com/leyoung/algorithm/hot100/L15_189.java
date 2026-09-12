package com.leyoung.algorithm.hot100;

import java.util.Arrays;

class L15_189 {

    /**
     * 使用额外空间
     */
    public void rotate1(int[] nums, int k) {
        int len = nums.length;
        int realK = k % len;
        if (realK >= len) {
            return;
        }


        int[] pre = Arrays.copyOfRange(nums, 0, len - realK);
        int[] suffix = Arrays.copyOfRange(nums, len - realK, len);

        for (int i = 0; i < suffix.length; i++) {
            nums[i] = suffix[i];
        }

        for (int i = 0; i < pre.length; i++) {
            nums[i + realK] = pre[i];
        }
    }

    /**
     * 使用额外空间
     */
    public void rotate1_2(int[] nums, int k) {
        int n = nums.length;
        int[] newArr = new int[n];
        for (int i = 0; i < n; ++i) {
            newArr[(i + k) % n] = nums[i];
        }
        System.arraycopy(newArr, 0, nums, 0, n);
    }


    /**
     * 翻转数组，三次翻转
     */
    public void rotate3(int[] nums, int k) {
        int len = nums.length;
        int realK = k % len;
        if (realK == len) {
            return;
        }

        reverse(nums, 0, len - 1);
        reverse(nums, 0, realK - 1);
        reverse(nums, realK, len - 1);
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            nums[start] = nums[start] ^ nums[end];
            nums[end] = nums[start] ^ nums[end];
            nums[start] = nums[start] ^ nums[end];

            start++;
            end--;
        }
    }


    /**
     * 环状替换
     */
    public void rotate2(int[] nums, int k) {
        int len = nums.length;
        int realK = k % len;
        if (realK == len) {
            return;
        }
        // 求最大公约数，就是环的数量
        int ringNums = gcd(len, k);

        // 从每个环的起点开始，一路移动元素
        for (int start = 0; start < ringNums; start++) {
            int current = start;
            int pre = nums[start];

            do {
                // 要交换到的位置(也就是当前数要挪到的位置)
                int next = (current + k) % len;

                // 交换
                int tmp = nums[next];
                nums[next] = pre;
                pre = tmp;

                current = next;

            } while (start != current);
        }

    }

    private int gcd(int x, int y) {
        return y > 0 ? gcd(y, x % y) : x;
    }

    public static void main(String[] args) {
        L15_189 sol = new L15_189();
        int[] ints = {1, 2, 3, 4, 5, 6, 7};
//        sol.rotate1(ints, 3);
//        sol.rotate1_2(ints, 3);
        sol.rotate2(ints, 3);
//        sol.rotate3(ints, 3);
        System.out.println(Arrays.toString(ints));
//
//        int[] ints = {1, 2};
//        sol.rotate(ints, 3);
//        System.out.println(Arrays.toString(ints));
    }
}