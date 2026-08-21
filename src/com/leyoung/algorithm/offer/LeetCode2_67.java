package com.leyoung.algorithm.offer;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * 给你两个二进制字符串 a 和 b ，以二进制字符串的形式返回它们的和。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入:a = "11", b = "1"
 * 输出："100"
 * 示例 2：
 * <p>
 * 输入：a = "1010", b = "1011"
 * 输出："10101"
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= a.length, b.length <= 104
 * a 和 b 仅由字符 '0' 或 '1' 组成
 * 字符串如果不是 "0" ，就不含前导零
 *
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode2_67 {

    public String addBinary2(String a, String b) {
        // i：a字符串指针，初始指向最后一位（最低位）
        int i = a.length() - 1;
        // j：b字符串指针，初始指向最后一位
        int j = b.length() - 1;
        // carry 进位，初始没有进位
        int carry = 0;
        // StringBuilder 保存每一位计算结果（低位先存入）
        StringBuilder sb = new StringBuilder();

        // 循环条件：还有字符没遍历 或者 仍有进位需要处理
        while (i >= 0 || j >= 0 || carry > 0) {
            int numA = 0;
            // 如果i没有越界，取出当前字符转为数字
            if (i >= 0) {
                numA = a.charAt(i) - '0';
                i--;
            }

            int numB = 0;
            if (j >= 0) {
                numB = b.charAt(j) - '0';
                j--;
            }

            // 当前位总和 = a当前位 + b当前位 + 上一轮进位
            int sum = numA + numB + carry;
            // 当前二进制位：sum % 2
            sb.append(sum % 2);
            // 新进位：sum / 2
            carry = sum / 2;
        }

        // 我们先存的是低位，需要反转得到正确顺序
        return sb.reverse().toString();
    }


    public String addBinary(String a, String b) {

        // 进位
        int pre = 0;
        // 字符串a最后一位指针
        int ia = a.length() - 1;
        // 字符串b最后一位指针
        int ib = b.length() - 1;

        StringBuilder sb = new StringBuilder();
        while (ia >= 0 || ib >= 0 || pre > 0) {

            int i1 = ia < 0 ? 0 : Integer.parseInt(a.charAt(ia) + "");
            ia --;

            int i2 = ib < 0 ? 0 : Integer.parseInt(b.charAt(ib) + "");
            ib --;

            int sum = i1 + i2 + pre;

            sb.append(sum % 2);
            pre = sum / 2;
        }


        return sb.reverse().toString();
    }

    // 测试入口
    public static void main(String[] args) {
        LeetCode2_67 solution = new LeetCode2_67();
        System.out.println(solution.addBinary("11", "1"));      // 100
        System.out.println(solution.addBinary("1010", "1011")); // 10101
    }
}
