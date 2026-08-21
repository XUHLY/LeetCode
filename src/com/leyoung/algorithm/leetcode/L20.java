package com.leyoung.algorithm.leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L20 {
    public boolean isValid(String s) {

        char[] chars = s.toCharArray();
        Deque<Character> stack = new ArrayDeque<>();

        for (char aChar : chars) {
            if (!stack.isEmpty()) {
                if (stack.peek() == ')' || stack.peek() == '}' || stack.peek() == ']') {
                    return false;
                }
                if (aChar - stack.peek() == 1 || aChar - stack.peek() == 2) {
                    stack.pop();
                    continue;
                }
                stack.push(aChar);
            } else {
                stack.push(aChar);
            }

        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        L20 l20 = new L20();
        System.out.println(l20.isValid("()"));
        System.out.println(l20.isValid("()[]{}"));
        System.out.println(l20.isValid("(]"));
        System.out.println(l20.isValid("([])"));
        System.out.println(l20.isValid("([)]"));
    }
}
