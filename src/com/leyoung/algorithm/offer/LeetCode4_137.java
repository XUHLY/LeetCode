package com.leyoung.algorithm.offer;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 *
 * 给你一个整数数组 nums ，除某个元素仅出现 一次 外，其余每个元素都恰出现 三次 。请你找出并返回那个只出现了一次的元素。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：nums = [2,2,3,2]
 * 输出：3
 * 示例 2：
 * <p>
 * 输入：nums = [0,1,0,1,0,1,100]
 * 输出：100
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= nums.length <= 3 * 104
 * -231 <= nums[i] <= 231 - 1
 * nums 中，除某个元素仅出现 一次 外，其余每个元素都恰出现 三次
 * <p>
 * <p>
 * 进阶：你的算法应该具有线性时间复杂度。 你可以不使用额外空间来实现吗？
 *
 * @author huangliyang
 * @description
 * @date 2026/7/28
 */
public class LeetCode4_137 {


    public int singleNumber2(int[] nums) {
        int result = 0;
        // int一共32位，循环检查每一个二进制位
        for (int bit = 0; bit < 32; bit++) {
            // 统计当前bit位置上 1 的总数
            int countOne = 0;
            for (int num : nums) {
                // (num >> bit) 将目标位移到最低位
                // & 1 取出最低位，得到0或1
                countOne += (num >> bit) & 1;
            }
            // 如果1的总数模3等于1，说明目标数字这一位是1
            if (countOne % 3 == 1) {
                // 1 << bit：构造只有当前bit位为1的数字
                // |= 把result的这一位设置成1
                result |= (1 << bit);
            }
        }
        return result;
    }

    public int singleNumber(int[] nums) {
        // one：记录只出现1次的位
        // two：记录只出现2次的位
        int one = 0;
        int two = 0;
        for (int num : nums) {
            /*
             * 更新one：
             * one ^ num：叠加当前数字
             * & ~two：如果该位已经出现2次(two对应位为1)，one强制置0
             */
            one = (one ^ num) & ~two;
            /*
             * 更新two（必须在one更新之后执行！顺序不能调换）
             */
            two = (two ^ num) & ~one;
        }
        // 只出现一次的数字保存在one中
        return one;
    }


    /**
     * 自己解答
     *
     * @param nums
     * @return
     */
    public int singleNumber9(int[] nums) {
        Map<Integer, Integer> flag = new HashMap<>();
        for (int num : nums) {
            flag.compute(num, (k, exist) -> exist == null ? 1 : exist + 1);
        }

        Integer result = 0;
        for (Map.Entry<Integer, Integer> entry : flag.entrySet()) {
            if (entry.getValue().intValue() <= 1) {
                result = entry.getKey();
            }
        }
        return result;
    }

    // 测试入口
    public static void main(String[] args) {
        LeetCode4_137 sol = new LeetCode4_137();
        System.out.println(sol.singleNumber(new int[]{2, 2, 3, 2})); //3
        System.out.println(sol.singleNumber(new int[]{0, 1, 0, 1, 0, 1, 100})); //100
    }
}
