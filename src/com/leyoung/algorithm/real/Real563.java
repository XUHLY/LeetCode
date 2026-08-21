package com.leyoung.algorithm.real;

/**
 * @author huangliyang
 * @description 在AI助手的技能系统中，执行链由多个Skill按顺序排列。每个Skill有一个类型标记:
 * ·type[i]=0:基础类型Skill,无依赖，可以独立执行
 * ·type[i]=1:扩展类型Skill，依赖前一个Skill执行
 * ·type[i]=2:高级类型Skill，依赖前两个Skill执行
 * 执行链的完整性规则:
 * <p>
 * 1.首元素限制:执行链不能以扩展类型(type=1)或高级类型(type=2)开头，必须以基础类型(type=0)开头
 * <p>
 * 2.依赖传递:
 * 。扩展类型(type=1)的直接前驱必须是基础类型(type=0)
 * 。高级类型(type=2)的前驱和前前驱都必须是基础类型(type=0)
 * 3.链式依赖:每两个相邻的基础类型之间最多允许存在一个扩展类型或高级类型
 * <p>
 * 给定一个类型数组Qtype，找到最长的连续Skill子链，使得子链满足完整性规则。返回该子链的长度。
 * <p>
 * 数据规模0≤type.length≤2000
 * <p>
 * 样例1
 * <p>
 * 输入
 * <p>
 * 0,0,0
 * <p>
 * 输出
 * <p>
 * 3
 * <p>
 * 说明
 * <p>
 * 全部为基础类型，满足规则
 * <p>
 * 样例2
 * <p>
 * 输入
 * <p>
 * 0,1,0,1
 * <p>
 * 输出
 * <p>
 * 4
 * <p>
 * 说明
 * <p>
 * 0一>1√(基础后接扩展)
 * <p>
 * 1>0√(扩展后接基础)
 * <p>
 * 0>1√(基础后接扩展)
 * <p>
 * 无违反规则,整个链有效
 * <p>
 * 样例3
 * <p>
 * 输入
 * <p>
 * 2,0,0
 * <p>
 * 输出
 * <p>
 * 2
 * 说明
 * <p>
 * 首元素违规
 * @date 2026/8/20
 */
public class Real563 {


    public int valida(int[] links) {

        int maxLen = 0;
        int len = links.length;

        for (int left = 0; left < len; left++) {
            if (links[left] != 0) {
                continue;
            }
            int right = left + 1;

            while (right < len) {
                if (links[right] == 0 && right - left >= 2) {
                    if (links[right - 1] != 0 && links[right - 2] != 0) {
                        break;
                    }
                }

                if (links[right] == 1 && links[right - 1] != 0) {
                    break;
                }


                if (links[right] == 2) {
                    if (links[right - 1] != 0) {
                        break;
                    }

                    if (right - left >= 2) {
                        if (links[right - 2] != 0) {
                            break;
                        }
                    }
                }

                right++;

            }

            maxLen = Math.max(maxLen, right - left);
        }
        return maxLen;
    }


    public int valida2(int[] links) {
        int maxLen = 0;
        int len = links.length;

        for (int left = 0; left < len; left++) {
            if (links[left] != 0) {
                continue;
            }
            int lastZero = left;
            int right = left + 1;

            while (right < len) {
                int curr = links[right];

                //规则3：遇到0，校验和上一个0中间非0数量不能>1
                if (curr == 0) {
                    int gap = right - lastZero - 1;
                    if (gap > 1) {
                        break;
                    }
                    lastZero = right;
                }

                //type=1校验：前一个必须是0
                if (curr == 1) {
                    if (links[right - 1] != 0) {
                        break;
                    }
                }

                //type=2校验：子链内部前面必须至少2个元素，并且前两个都是0
                if (curr == 2) {
                    //子链内当前位置前面元素个数 right-left
                    if ((right - left) < 2) {
                        //子链内部前面不足2个skill，非法
                        break;
                    }
                    if (links[right - 1] != 0 || links[right - 2] != 0) {
                        break;
                    }
                }
                right++;
            }
            maxLen = Math.max(maxLen, right - left);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        Real563 real563 = new Real563();
        System.out.println(real563.valida(new int[]{0, 0, 0})); // 3
        System.out.println(real563.valida(new int[]{0, 1, 0, 1})); // 4
        System.out.println(real563.valida(new int[]{2, 0, 0}));// 2
        System.out.println(real563.valida(new int[]{0, 2, 0}));//3
        System.out.println(real563.valida(new int[]{0, 1, 1}));//2

    }
}
