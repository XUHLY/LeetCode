package com.leyoung.algorithm.hot100;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

class L71_394 {
    public String decodeString(String s) {
        Deque<String> stack = new LinkedList<>();
        for (int i = s.length() - 1; i >= 0; i--) {
            String curr = String.valueOf(s.charAt(i));
            if (!"[".equals(curr) && !"]".equals(curr)) {
                stack.push(curr);
            }

            if ("]".equals(curr)) {
                StringBuilder merge = new StringBuilder();
                while (!stack.isEmpty()) {
                    merge.append(stack.pop());
                }
                if (merge.toString().length() != 0) {
                    stack.push(merge.toString());
                }
                stack.push(curr);
            }

            if ("[".equals(curr)) {

                i --;
                int count = Integer.parseInt(String.valueOf(s.charAt(i)));

                StringBuilder merge = new StringBuilder();
                while (!stack.isEmpty()) {
                    String top = stack.pop();
                    if ("]".equals(top)) {
                        break;
                    }
                    merge.append(top);
                }
                String tmp = merge.toString();
                for (int j = 1; j < count; j++) {
                    merge.append(tmp);
                }
                stack.push(merge.toString());
            }
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.toString();
    }


    /**
     * 双栈
     */
    public String decodeString1(String s) {
        Deque<Integer> countStack = new ArrayDeque<>(); // 存储数字
        Deque<String> stringStack = new ArrayDeque<>(); // 存储字符串
        String currentString = ""; // 当前解码字符串
        int k = 0; // 当前的倍数

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                k = k * 10 + (ch - '0'); // 处理多位数
            } else if (ch == '[') {
                // 遇到 '['，将当前的字符串和数字推入各自的栈
                countStack.push(k);
                stringStack.push(currentString);
                currentString = ""; // 重置当前字符串
                k = 0; // 重置倍数
            } else if (ch == ']') {
                // 遇到 ']'，解码
                StringBuilder temp = new StringBuilder(stringStack.pop());
                int repeatTimes = countStack.pop();
                for (int i = 0; i < repeatTimes; i++) {
                    temp.append(currentString); // 重复当前字符串
                }
                currentString = temp.toString(); // 更新当前字符串
            } else {
                // 如果是字母，直接加到当前字符串
                currentString += ch;
            }
        }

        return currentString;
    }


    String src;
    int ptr;

    /**
     * 递归
     */
    public String decodeString2(String s) {
        src = s;
        ptr = 0;
        return getString();
    }

    public String getString() {
        if (ptr == src.length() || src.charAt(ptr) == ']') {
            // String -> EPS
            return "";
        }

        char cur = src.charAt(ptr);
        int repTime = 1;
        String ret = "";

        if (Character.isDigit(cur)) {
            // String -> Digits [ String ] String
            // 解析 Digits
            repTime = getDigits();
            // 过滤左括号
            ++ptr;
            // 解析 String
            String str = getString();
            // 过滤右括号
            ++ptr;
            // 构造字符串
            while (repTime-- > 0) {
                ret += str;
            }
        } else if (Character.isLetter(cur)) {
            // String -> Char String
            // 解析 Char
            ret = String.valueOf(src.charAt(ptr++));
        }

        return ret + getString();
    }

    public int getDigits() {
        int ret = 0;
        while (ptr < src.length() && Character.isDigit(src.charAt(ptr))) {
            ret = ret * 10 + src.charAt(ptr++) - '0';
        }
        return ret;
    }




    public static void main(String[] args) {
        L71_394 sol = new L71_394();
//        System.out.println(sol.decodeString("3[a]2[bc]"));
//        System.out.println(sol.decodeString("3[a2[c]]"));
//        System.out.println(sol.decodeString("2[abc]3[cd]ef"));
//        System.out.println(sol.decodeString("abc3[cd]xyz"));
//        System.out.println(sol.decodeString("100[leetcode]"));
        System.out.println(sol.decodeString1("abc3[cd]xyz"));
        System.out.println(sol.decodeString1("100[leetcode]"));
    }
}

