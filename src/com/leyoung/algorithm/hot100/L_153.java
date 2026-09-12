package com.leyoung.algorithm.hot100;

class L_153 {

    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        while (low < high) {
            int pivot = low + (high - low) / 2;
            if (nums[pivot] < nums[high]) {
                high = pivot;
            } else {
                low = pivot + 1;
            }
        }
        return nums[low];
    }

    public static void main(String[] args) {
        L_153 solution = new L_153();
        System.out.println(solution.findMin(new int[]{3, 4, 5, 1, 2}));
    }
}