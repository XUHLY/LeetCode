package com.leyoung.algorithm.offer;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode37_735 {

    /**
     * 自己解答
     *
     * @param asteroids
     * @return
     */
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> asteroidsStack = new ArrayDeque<>();


        for (int asteroid : asteroids) {
            boolean isDelete = false;

            while (!asteroidsStack.isEmpty() && !isDelete) {
                Integer top = asteroidsStack.peek();

                // 前一个右移  当前左移才会碰撞
                if (top > 0 && asteroid < 0) {
                    if (Math.abs(top) == Math.abs(asteroid)) {
                        // 两个相等  一起消失
                        isDelete = true;
                        asteroidsStack.pop();
                    } else if (Math.abs(top) > Math.abs(asteroid)) {
                        // 当前碰撞小时
                        isDelete = true;
                    } else {
                        asteroidsStack.pop();
                    }
                } else {
                    break;
                }
            }
            if (!isDelete) {
                asteroidsStack.push(asteroid);
            }
        }

        int[] result = new int[asteroidsStack.size()];
        for (int i = asteroidsStack.size() - 1; i >= 0; i--) {
            result[i] = asteroidsStack.pop();
        }

        return result;
    }


    /**
     * 循环优化
     *
     * @param asteroids
     * @return
     */
    public int[] asteroidCollision2(int[] asteroids) {
        Deque<Integer> asteroidsStack = new ArrayDeque<>();
        for (int asteroid : asteroids) {
            boolean alive = true;

            // 前一个右移  当前左移才可能碰撞
            while (!asteroidsStack.isEmpty() && alive && asteroidsStack.peek() > 0 && asteroid < 0) {
                Integer top = asteroidsStack.peek();
                // 栈顶值比当前值小时，当前值存活；否则不存活（当前元素爆炸）
                alive = top < -asteroid;
                // 栈顶比小于等于当前值时，需要弹出(栈顶爆炸)
                if (top <= -asteroid) {
                    asteroidsStack.pop();
                }
            }
            if (alive) {
                asteroidsStack.push(asteroid);
            }
        }

        int[] result = new int[asteroidsStack.size()];
        for (int i = asteroidsStack.size() - 1; i >= 0; i--) {
            result[i] = asteroidsStack.pop();
        }

        return result;
    }

    public static void main(String[] args) {
        LeetCode37_735 sol = new LeetCode37_735();
        System.out.println(Arrays.toString(sol.asteroidCollision(new int[]{5, 10, -5})));
    }
}
