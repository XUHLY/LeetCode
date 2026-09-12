package com.leyoung.algorithm.hot100;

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
                i--;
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

    public static void main(String[] args) {
        L71_394 sol = new L71_394();
        System.out.println(sol.decodeString("3[a]2[bc]"));
        System.out.println(sol.decodeString("3[a2[c]]"));
        System.out.println(sol.decodeString("2[abc]3[cd]ef"));
        System.out.println(sol.decodeString("abc3[cd]xyz"));
    }
}

