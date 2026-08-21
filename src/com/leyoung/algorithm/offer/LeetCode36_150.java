package com.leyoung.algorithm.offer;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/**
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode36_150 {

    public int evalRPN(String[] tokens) {

        List<String> fList = Arrays.asList("+", "-", "*", "/");

        Deque<Integer> numsStack = new ArrayDeque<>();

        for (String token : tokens) {
            if (!fList.contains(token)) {
                numsStack.push(Integer.valueOf(token));
            } else {
                int temp;
                Integer rightNum = numsStack.pop();
                Integer leftNum = numsStack.pop();
                switch (token) {
                    case "+":
                        temp = leftNum + rightNum;
                        break;
                    case "-":
                        temp = leftNum - rightNum;
                        break;
                    case "*":
                        temp = leftNum * rightNum;
                        break;
                    case "/":
                        temp = leftNum / rightNum;
                        break;
                    default:
                        throw new IllegalArgumentException();
                }
                numsStack.push(temp);
            }

        }

        return numsStack.pop();
    }

    public static void main(String[] args) {
        LeetCode36_150 sol = new LeetCode36_150();
    }
}
