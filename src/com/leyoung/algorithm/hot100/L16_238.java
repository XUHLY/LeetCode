package com.leyoung.algorithm.hot100;

import java.util.Arrays;

class L16_238 {

    public int[] productExceptSelf(int[] nums) {
        int len = nums.length;

        int[] result = new int[len];

        // 构造前缀积
        int[] pre = new int[len];
        pre[0] = nums[0];

        // 反向构造后缀积
        int[] suffix = new int[len];
        suffix[len - 1] = nums[len - 1];


        for (int i = 1; i < len; i++) {
            pre[i] = pre[i - 1] * nums[i];
        }

        for (int i = len - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i];
        }

        // 当前位置值 = 除自己之外的  前缀积 * 后缀积
        for (int i = 0; i < result.length; i++) {
            int preTmp = i == 0 ? 1 : pre[i - 1];
            int suffixTmp = i == len - 1 ? 1 : suffix[i + 1];
            result[i] = preTmp * suffixTmp;
        }

        return result;
    }


    /**
     * 逻辑优化
     */
    public int[] productExceptSelf1(int[] nums) {
        int len = nums.length;

        int[] result = new int[len];

        // 构造前缀积
        int[] left = new int[len];
        left[0] = 1;
        for (int i = 1; i < len; i++) {
            left[i] = left[i - 1] * nums[i - 1];
        }

        // 反向构造后缀积
        int[] right = new int[len];
        right[len - 1] = 1;

        for (int i = len - 2; i >= 0; i--) {
            right[i] = right[i + 1] * nums[i + 1];
        }

        // 当前位置值 = 除自己之外的  前缀积 * 后缀积
        for (int i = 0; i < result.length; i++) {
            result[i] = left[i] * right[i];
        }

        return result;
    }

    /**
     * 空间复杂度为 O（1）
     */
    public int[] productExceptSelf2(int[] nums) {
        int length = nums.length;
        int[] answer = new int[length];

        // answer[i] 表示索引 i 左侧所有元素的乘积
        // 因为索引为 '0' 的元素左侧没有元素， 所以 answer[0] = 1
        answer[0] = 1;
        for (int i = 1; i < length; i++) {
            answer[i] = nums[i - 1] * answer[i - 1];
        }

        // R 为右侧所有元素的乘积
        // 刚开始右边没有元素，所以 R = 1
        int R = 1;
        for (int i = length - 1; i >= 0; i--) {
            // 对于索引 i，左边的乘积为 answer[i]，右边的乘积为 R
            answer[i] = answer[i] * R;
            // R 需要包含右边所有的乘积，所以计算下一个结果时需要将当前值乘到 R 上
            R *= nums[i];
        }
        return answer;
    }

    public static void main(String[] args) {
        L16_238 sol = new L16_238();
        System.out.println(Arrays.toString(sol.productExceptSelf(new int[]{1, 2, 3, 4})));
        System.out.println(Arrays.toString(sol.productExceptSelf(new int[]{-1, 1, 0, -3, 3})));
    }
}