package com.leyoung.algorithm.hot100;

import java.util.ArrayList;
import java.util.List;

/**
 * @author huangliyang
 * @description
 * @date 2026/9/11
 */
public class L_22 {
    List<String> result = new ArrayList<>();

    /**
     * 回溯
     */
    public List<String> generateParenthesis(int n) {
        result.clear();
        backtrack(n, new StringBuilder(), 0, 0);
        return result;
    }

    private void backtrack(int n, StringBuilder path, int open, int close) {
        if (path.length() == 2 * n) {
            result.add(path.toString());
            return;
        }

        // 左括号小于n时才可以继续添加一个
        if (open < n) {
            path.append("(");
            backtrack(n, path, open + 1, close);
            path.deleteCharAt(path.length() - 1);
        }

        // 右括号小于左括号数量时才可以继续添加一个
        if (close < open) {
            path.append(")");
            backtrack(n, path, open, close + 1);
            path.deleteCharAt(path.length() - 1);
        }
    }

    public static void main(String[] args) {
        L_22 sol = new L_22();
        System.out.println(sol.generateParenthesis(3));
        System.out.println(sol.generateParenthesis(1));

    }
}
