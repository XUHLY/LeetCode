package com.leyoung.algorithm.real;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/**
 * @author huangliyang
 * @description 题目内容
 * 张老师组织了一场线上模拟考试，并要求考生使用学号登录网站进行考试。考试完成后张老师发现试卷提交不全，他需要找到哪些同学没有交卷。
 * 若班级内有 N 个学生，则学号从 1 开始到 N 结束，每个学生一个学号。一个班级内学生个数不超过 80，即 0 < N <= 80。
 * 请你编写一个程序，帮助张老师快速找到哪些学号的学生没有交卷。
 * <p>
 * 输入描述
 * 班级内学生数量。
 * 交卷学生的学号列表，由于是按照交卷时间排序的，学号是乱序的，同时本题确保学号是合法的，不存在小于 1 或大于 N 的学号。
 * 输出描述
 * 未交卷学生的学号列表，按照学号升序排列。
 * 样例 1
 * 输入：
 * 10
 * 1,5,3,2,6,7,8,9,10
 * 输出：
 * 4
 * 说明：
 * 班级内共有 10 人，学号 1-10，学号为 4 的学生没有交卷。
 * 样例 2
 * 输入：
 * 10
 * 9,2,3,5,6,7
 * 输出：
 * 1,4,8,10
 * 说明：
 * 班级内共有 10 人，学号 1,4,8,10 的学生没有交卷。
 * 样例 3
 * 输入：
 * 10
 * 9,1,2,4,5,3,7,8,6,10
 * 输出：
 * 空字符串
 * 说明：
 * 所有学生均进行了交卷，因此输出为空字符串。
 * @date 2026/8/19
 */
public class Real594 {

    Integer[] exec(int studentNum, int[] students) {

        HashSet<Integer> exist = new HashSet<>();
        for (int student : students) {
            exist.add(student);
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= studentNum; i++) {
            if (!exist.contains(i)) {
                list.add(i);
            }
        }

        Integer[] array = list.toArray(new Integer[list.size()]);
        Arrays.sort(array);
        return array;

    }

    public static void main(String[] args) {
        Real594 real594 = new Real594();
        System.out.println(Arrays.toString(real594.exec(10, new int[]{1, 5, 3, 2, 6, 7, 8, 9, 10})));
        System.out.println(Arrays.toString(real594.exec(10, new int[]{9, 2, 3, 5, 6, 7})));
        System.out.println(Arrays.toString(real594.exec(10, new int[]{9, 1, 2, 4, 5, 3, 7, 8, 6, 10})));
    }
}
