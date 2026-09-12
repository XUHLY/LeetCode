package com.leyoung.algorithm.hot100;

class L_33 {

    public int search(int[] nums, int target) {
        int len = nums.length;

        if (len == 0) {
            return -1;
        }
        if (len == 1) {
            return nums[0] == target ? 0 : -1;
        }


        int left = 0;
        int right = len - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int midNum = nums[mid];
            if (midNum == target) {
                return mid;
            }

            if (nums[0] <= midNum) {
                if (midNum > target && nums[0] <= target) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (midNum < target && nums[len - 1] >= target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        L_33 solution = new L_33();
        System.out.println(solution.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
    }
}