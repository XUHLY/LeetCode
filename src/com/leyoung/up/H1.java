package com.leyoung.up;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/23
 */
public class H1 {

    /**
     * 代码中的类名、方法名、参数名已经指定，请勿修改，直接返回方法规定的值即可
     *
     * @param tiles int整型一维数组 棋盘
     * @return int整型
     */
    public int GetMinSteps(int[] tiles) {
        // write code here

        int len = tiles.length;
        int step = 0;
        for (int i = 0; i < len; i++) {
            int tile = tiles[i];

            if (tile == -1) {
                return -1;
            }

            if (i != len - 1) {
                step++;
            }

            if (tile == 1) {
                i++;
            }
        }
        return step;
    }

    public static void main(String[] args) {
        H1 h1 = new H1();
        System.out.println(h1.GetMinSteps(new int[]{0, 1, -1, 0, 0})); // 3
        System.out.println(h1.GetMinSteps(new int[]{1, 0, -1, 0})); // -1
        System.out.println(h1.GetMinSteps(new int[]{0, 1, -1, 0, 0})); // 3
    }

}
