package com.leyoung.algorithm.hot100;

class L21_240 {

    /**
     * 每一行进行二分查找
     */
    public boolean searchMatrix(int[][] matrix, int target) {
        int rowLen = matrix.length;
        int colLen = matrix[0].length;

        for (int i = 0; i < rowLen; i++) {
            boolean exist = search(matrix[i], target);
            if (exist) {
                return true;
            }
        }
        return false;
    }

    private boolean search(int[] matrix, int target) {
        int left = 0;
        int right = matrix.length - 1;
        while (left <= right) {
            int mid = left + ((right - left) >> 1);
            if (matrix[mid] == target) {
                return true;
            }

            if (matrix[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return false;
    }


    public boolean searchMatrix2(int[][] matrix, int target) {
        int rowLen = matrix.length;
        int colLen = matrix[0].length;


        int row = 0;
        int col = colLen - 1;

        while (row < rowLen && col >= 0) {
            if (matrix[row][col] == target) {
                return true;
            }

            if (matrix[row][col] > target) {
                col--;
            } else {
                row++;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        L21_240 sol = new L21_240();
        int[][] ints = {{1, 4, 7, 11, 15}, {2, 5, 8, 12, 19}, {3, 6, 9, 16, 22}, {10, 13, 14, 17, 24}, {18, 21, 23,
                26, 30}};
//        System.out.println(sol.searchMatrix(ints, 5));
        System.out.println(sol.searchMatrix2(ints, 5));
    }
}