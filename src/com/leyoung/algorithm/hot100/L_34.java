package com.leyoung.algorithm.hot100;

import java.util.Arrays;

class L_34 {

    public int[] searchRange(int[] nums, int target) {

        int left = binarySearch(nums, target, true);
        int right = binarySearch(nums, target, false) -1;

        if (left <= right && right < nums.length && nums[left] == target && nums[right] == target) {
            return new int[]{left, right};
        }
        return new int[]{-1, -1};
    }

    private int binarySearch(int[] nums, int target,boolean lower) {
        int len = nums.length;
        int idx = len;

        int left = 0;
        int right = len - 1;

        while (left <= right) {
            int mid =  left + (right - left) / 2;

            if (nums[mid] > target || (lower && nums[mid] >= target)) {
                right = mid - 1;
                idx = mid;
            }  else {
                left = mid + 1;
            }
        }

        return idx;
    }

    public static void main(String[] args) {
        L_34 solution = new L_34();
        System.out.println(Arrays.toString(solution.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8)));
    }
}