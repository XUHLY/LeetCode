package com.leyoung.algorithm.real;

import java.util.HashSet;
import java.util.Set;

/**
 * 某智慧园区管理系统记录了 N 个连续能源使用时段。
 * 每个时段使用的能源类型用整数表示。
 * 1 表示太阳能，2 表示风能，3 表示电能，4 表示天然气，5 表示地热能。
 * 管理员需要分析连续使用不超过 2 种能源的最长时段长度。
 * 请计算这个最大长度。
 * <p>
 * 输入描述
 * 输入一行逗号分隔的整数数组，表示各时段能源类型。
 * 数组长度范围为 1 到 100000。
 * 能源类型为 1 到 5 的整数。
 * 如果输入为空，则输出 0。
 * 输出描述
 * 输出最长连续时段的长度。
 * <p>
 * 样例 1
 * 输入：
 * 1,2,1,2,3,2,2,2
 * 输出：
 * 5
 * 说明：
 * 最长满足条件的连续时段是 2,3,2,2,2，长度为 5。
 * 样例 2
 * 输入：
 * 1,2,3,4,5
 * 输出：
 * 2
 * 说明：
 * 每个时段都不一样，最长只能取任意两个相邻时段。
 *
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class Real1 {

    public int maxProduct(int[] times) {
        // count[1]~count[5] 记录1~5能源在窗口内出现次数
        int[] count = new int[6];
        int left = 0;
        int maxLen = 0;
        // 当前窗口内能源种类数量
        int typeNum = 0;

        for (int right = 0; right < times.length; right++) {
            int cur = times[right];
            // 如果当前能源窗口内计数为0，代表新增一种能源
            if (count[cur] == 0) {
                typeNum++;
            }
            count[cur]++;

            // 种类超过2，收缩左边界
            while (typeNum > 2) {
                int leftVal = times[left];
                count[leftVal]--;
                // 计数变为0，窗口失去该能源，种类减少
                if (count[leftVal] == 0) {
                    typeNum--;
                }
                left++;
            }
            // 更新最大长度
            maxLen = Math.max(maxLen, right - left + 1);

        }
        return maxLen;
    }

    public int maxProduct1(int[] times) {
        // 修复：数组至少一个元素，最小值至少是1
        if (times.length == 0) return 0;
        int maxLength = 1;
        int length = times.length;
        Set<Integer> exist = new HashSet<>();
        for (int i = 0; i < length; i++) {
            exist.clear();
            exist.add(times[i]);
            int currLength = 1;
            for (int j = i + 1; j < length; j++) {
                exist.add(times[j]);
                if (exist.size() <= 2) {
                    currLength++;
                    maxLength = Math.max(maxLength, currLength);
                } else {
                    break;
                }
            }
        }
        return maxLength;
    }


    public static void main(String[] args) {
        Real1 sol = new Real1();
        System.out.println(sol.maxProduct(new int[]{1, 2, 1, 2, 3, 2, 2, 2})); // 5
        System.out.println(sol.maxProduct(new int[]{1, 2, 3, 4, 5})); // 2
    }
}
