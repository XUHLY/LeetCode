package com.leyoung.algorithm.real;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @author huangliyang
 * @description 题目内容
 * 给定一个非负整数数组 nums，满足两个前提：数组长度为偶数，且数组中恰好有一半元素是偶数，另一半元素是奇数。
 * 请对数组进行重构，使所有位于偶数下标的元素都是偶数，所有位于奇数下标的元素都是奇数。
 * 同时，所有占据偶数下标的偶数元素需要按从小到大升序排列，所有占据奇数下标的奇数元素也需要按从小到大升序排列。
 * 返回满足条件的唯一重构数组。
 * 补充说明：2 <= n <= 20000，且 n 为偶数；0 <= nums[i] <= 1000；偶数和奇数数量严格相等。
 * <p>
 * 输入描述
 * 输入一行非负整数数组，元素之间用英文逗号分隔。
 * 输出描述
 * 输出重构后的数组，元素之间用英文逗号分隔。
 * <p>
 * 样例 1
 * 输入：
 * 4,2,5,7
 * 输出：
 * 2,5,4,7
 * 说明：
 * 偶数元素 4、2 升序后为 2、4；奇数元素 5、7 升序后为 5、7。
 * 样例 2
 * 输入：
 * 1,3,2,6,8,5
 * 输出：
 * 2,1,6,3,8,5
 * 说明：
 * 偶数元素为 2、6、8，奇数元素为 1、3、5，分别升序后交替放入偶数和奇数下标。
 * 样例 3
 * 输入：
 * 9,0,3,4,7,2
 * 输出：
 * 0,3,2,7,4,9
 * 说明：
 * 偶数元素 0、4、2 升序为 0、2、4；奇数元素 9、3、7 升序为 3、7、9。
 * @date 2026/8/19
 */
public class Real601 {

    public void sort(int[] s) {

        int len = s.length;

        List<Integer> s1 = new ArrayList<>(len >> 1);
        List<Integer> s2 = new ArrayList<>(len >> 1);

        for (int num : s) {
            if ((num & 1) == 1) {
                s1.add(num);
            } else {
                s2.add(num);
            }
        }

        Collections.sort(s1);
        Collections.sort(s2);

        int sf1 = 0, sf2 = 0;
        for (int i = 0; i < len; i++) {
            if ((i & 1) == 1) {
                s[i] = s1.get(sf1 ++);
            }else {
                s[i] = s2.get(sf2 ++);
            }
        }
    }

    public static void main(String[] args) {

        Real601 sol = new Real601();

        int[] s = {4, 2, 5, 7};
        int[] s2 = {1, 3, 2, 6, 8, 5};
        int[] s3 = {9, 0, 3, 4, 7, 2};
        sol.sort(s);
        sol.sort(s2);
        sol.sort(s3);

        System.out.println(Arrays.toString(s));
        System.out.println(Arrays.toString(s2));
        System.out.println(Arrays.toString(s3));
    }

}
