package com.leyoung.algorithm.real;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author huangliyang
 * @description 题目内容
 * 某社区有多条广播线路，每条线路用一个大写英文字母编号表示，范围为 A 到 Z。当发送广播时，为减少操作次数，
 * 会将连续相邻编号且满足一定个数的线路合并为一个区间，用 起始编号-结束编号 的简写形式表示；不连续或不满足个数的线路则单独列出。
 * 合并后的结果要求按字母升序排列，各项之间用一个逗号分隔。
 * 若连续线路编号个数大于等于 3 个，则合并为一个区间，例如 B-F 表示 B、C、D、E、F 五条线路。
 * 若连续线路编号个数等于 2 个，不合并，仍各自单独列出，例如 A,B。
 * 若连续线路编号个数等于 1 个，单独列出。
 * 输入字母可能重复，合并时每个编号只计一次。
 * <p>
 * 输入描述
 * 第一行输入整数 n，表示需要广播的线路条数，范围为 1 到 26。
 * 第二行输入 n 个大写字母，空格分隔，表示发送广播的线路编号。
 * 输出描述
 * 输出一个字符串，表示合并后的广播线路列表，按字母升序排列，项间用英文逗号分隔。
 * <p>
 * 样例 1
 * 输入：
 * 6
 * G B A F D C
 * 输出：
 * A-D,F,G
 * 说明：
 * 去重排序后为 A B C D F G，A-D 连续 4 个，合并为 A-D；F 和 G 相邻但只有 2 个，不合并。
 * 样例 2
 * 输入：
 * 3
 * A C B
 * 输出：
 * A-C
 * 说明：
 * A B C 三个字母连续，合并为 A-C。
 * 样例 3
 * 输入：
 * 4
 * A A B B
 * 输出：
 * A,B
 * 说明：
 * 去重后仅剩 A B，虽然相邻但只有 2 个，不合并。
 * @date 2026/8/19
 */
public class Real610 {

    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int lines = sc.nextInt();
//
//        sc.nextLine();
//
//
//        String lineStr = sc.nextLine();
//


        extracted(6, "G B A F D C"); // A-D,F,G
        extracted(3, "A C B"); // A-C
        extracted(4, "A A B B"); // A,B
    }

    private static void extracted(int lines, String lineStr) {

        char[] charArray = lineStr.replace(" ", "").toCharArray();
        Arrays.sort(charArray);

        //手动去重
        List<Character> charList = new ArrayList<>();
        for (int i = 0; i < charArray.length; i++) {
            if (i == 0 || charArray[i] != charArray[i - 1]) {
                charList.add(charArray[i]);
            }
        }
        Character[] array = charList.toArray(new Character[charList.size()]);

        List<String> result = new ArrayList<>();
        int left = 0;
        int realLen = array.length;
        for (int right = 0; right < realLen; right++) {
            // 符合条件一直向右扩展窗口
            int diff = right == realLen - 1 ?
                    Integer.MAX_VALUE : array[right + 1] - array[right];
            if (diff <= 1) {
                continue;
            }

            // 扩展到头，构造一个区间
            if (right - left >= 2) {
                result.add(array[left] + "-" + array[right]);
            }

            if (right - left == 1) {
                result.add(String.valueOf(array[left]));
                result.add(String.valueOf(array[right]));
            }

            if (right - left == 0) {
                result.add(String.valueOf(array[right]));
            }

            // 判断完成一个区间，收缩left
            left = right + 1;

        }

        System.out.println(result);
    }


}
