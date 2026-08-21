package com.leyoung.algorithm.real;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * @author huangliyang
 * @description 题目内容
 * 题目内容
 * 给定一个只包含大小写英文字母的字符串，请实现字符串压缩编码功能。
 * 压缩规则如下：
 * 如果字符连续出现次数大于 1，则用字符加上出现次数表示。
 * 如果字符连续出现次数等于 1，则直接输出字符。
 * <p>
 * 输入描述
 * 输入一行，包含一个字符串 str，长度范围为 1 到 1000。
 * 字符串只包含大小写英文字母。
 * 输出描述
 * 输出压缩后的字符串。
 * <p>
 * 样例 1
 * 输入：
 * aabcccccaaa
 * 输出：
 * a2bc5a3
 * 说明：
 * aa 压缩为 a2，b 单个字符直接输出，ccccc 压缩为 c5，aaa 压缩为 a3。
 * 样例 2
 * 输入：
 * b
 * 输出：
 * b
 * 说明：
 * 单个字符直接输出。
 * 样例 3
 * 输入：
 * AAbB
 * 输出：
 * A2bB
 * 说明：
 * 大小写敏感，AA 压缩为 A2，b 和 B 分别直接输出。
 * @date 2026/8/19
 */
public class Real591 {

    public String exec(String str) {
        char[] charArray = str.toCharArray();

        StringBuilder result = new StringBuilder();
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i <= charArray.length; i++) {
            char currChar = i == charArray.length ? '0' : charArray[i];

            char tmpC = 0;
            int size = 0;
            while (!stack.isEmpty() && currChar != stack.peek()) {
                tmpC = stack.pop();
                size++;
            }

            if (size > 0) {
                result.append(tmpC);
                if (size > 1) {
                    result.append(size);
                }
            }

            stack.push(currChar);
        }

        return result.toString();
    }


    public String exec2(String str) {
        char[] charArray = str.toCharArray();

        StringBuilder result = new StringBuilder();
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i <= charArray.length; i++) {
            boolean isEnd = (i == charArray.length);
            char currChar = isEnd ? ' ' : charArray[i];

            if (!stack.isEmpty() && currChar != stack.peek()) {
                result.append(stack.peek());
                if (stack.size() > 1) {
                    result.append(stack.size());
                }
                while (!stack.isEmpty()) {
                    stack.pop();
                }
            }
            // 哨兵字符不压栈！
            if (!isEnd) {
                stack.push(currChar);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Real591 real594 = new Real591();
        System.out.println(real594.exec("aabcccccaaa")); // a2bc5a3
        System.out.println(real594.exec("b")); // b
        System.out.println(real594.exec("AAbB"));// A2bB


        System.out.println(real594.exec2("aabcccccaaa")); // a2bc5a3
        System.out.println(real594.exec2("b")); // b
        System.out.println(real594.exec2("AAbB"));// A2bB
    }
}
