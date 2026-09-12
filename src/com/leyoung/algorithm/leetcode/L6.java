package com.leyoung.algorithm.leetcode;


/**
 * @author huangliyang
 * @description
 * @date 2026/8/20
 */
public class L6 {
    public String convert(String s, int numRows) {

        if (numRows < 2) {
            return s;
        }

        if (s.length() <= numRows) {
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];

        // 用flag标记 在z的拐点转弯（从上往下 + 1，从下往上 -1）
        int flag = -1;
        int i = 0;

        for (char c : s.toCharArray()) {
            rows[i] = rows[i] == null ? new StringBuilder() : rows[i];
            rows[i].append(c);
            if (i == 0 || i == numRows - 1) {
                flag = -flag;
            }
            i += flag;
        }

        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows) {
            result.append(row);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        L6 l20 = new L6();
        System.out.println(l20.convert("PAYPALISHIRING", 3)); // PAHNAPLSIIGYIR
        System.out.println(l20.convert("PAYPALISHIRING", 4)); // PINALSIGYAHRPI
    }
}
