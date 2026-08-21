package com.leyoung.algorithm.leetcode;

/**
 * @author huangliyang
 * @description 2、两数相加
 * @date 2021/11/10
 */
public class L2 {


    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode head = null;
        ListNode tail = null;
        int carry = 0;
        while (l1 != null || l2 != null) {
            int n1 = l1 == null ? 0 : l1.val;
            int n2 = l2 == null ? 0 : l2.val;

            int currentSum = n1 + n2 + carry;

            if (head == null) {
                head = tail = new ListNode(currentSum % 10);
            } else {
                tail.next = new ListNode(currentSum % 10);
                tail = tail.next;
            }


            carry = currentSum / 10;

            if (l1 != null) {
                l1 = l1.next;
            }

            if (l2 != null) {
                l2 = l2.next;
            }
        }

        if (carry > 0) {
            tail.next = new ListNode(carry);
        }

        return head;
    }

    /**
     * 给你两个 非空 的链表，表示两个非负的整数。它们每位数字都是按照 逆序 的方式存储的，并且每个节点只能存储 一位 数字。
     * <p>
     * 请你将两个数相加，并以相同形式返回一个表示和的链表。
     * <p>
     * 你可以假设除了数字 0 之外，这两个数都不会以 0 开头。
     *
     * <example>
     * 输入：l1 = [2,4,3], l2 = [5,6,4]
     * 输出：[7,0,8]
     * 解释：342 + 465 = 807.
     * </example>
     * <p>
     * 来源：力扣（LeetCode）
     * 链接：https://leetcode-cn.com/problems/add-two-numbers
     * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
     */
    public static void main(String[] args) {
        ListNode l1 = ListNode.getListNode(1, 2, 3);
        ListNode l2 = ListNode.getListNode(1, 2, 3);

        ListNode result = addTwoNumbers(l1, l2);

        System.out.println(result.toString());
    }


    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        public static ListNode getListNode(int... val) {
            ListNode head = null;
            ListNode tail = null;

            for (int e : val) {
                if (head == null) {
                    head = tail = new ListNode(e);
                } else {
                    tail.next = new ListNode(e);
                    tail = tail.next;
                }
            }
            return head;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}























