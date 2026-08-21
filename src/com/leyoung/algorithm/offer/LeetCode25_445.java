package com.leyoung.algorithm.offer;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class LeetCode25_445 {

    /**
     * 自己写的
     * @param l1
     * @param l2
     * @return
     */
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ArrayDeque<ListNode> l1q = new ArrayDeque<>();
        ArrayDeque<ListNode> l2q = new ArrayDeque<>();

        ListNode p1 = l1, p2 = l2;
        while (p1 != null) {
            l1q.push(p1);
            p1 = p1.next;
        }

        while (p2 != null) {
            l2q.push(p2);
            p2 = p2.next;
        }

        int maxLen = Math.max(l1q.size(), l2q.size());

        ListNode tmpPre = new ListNode(-1);
        ListNode tmpS = null;
        int preMod = 0;
        for (int i = 0; i < maxLen; i++) {

            int l1Val = l1q.isEmpty() ? 0 : l1q.pop().val;
            int l2Val = l2q.isEmpty() ? 0 : l2q.pop().val;

            int currentVal = l1Val + l2Val + preMod;
            int realVal =  currentVal % 10;
            preMod = currentVal / 10;

            ListNode current = new ListNode(realVal);

            tmpS = tmpPre.next;

            current.next = tmpS;

            tmpPre.next = current;
        }

        if (preMod != 0) {
            tmpPre.val = preMod;
            return tmpPre;
        }

        return tmpPre.next;
    }
    

    /**
     * 官解  循环条件更便利
     * @param l1
     * @param l2
     * @return
     */
    public ListNode addTwoNumbers2(ListNode l1, ListNode l2) {
        Deque<Integer> stack1 = new ArrayDeque<Integer>();
        Deque<Integer> stack2 = new ArrayDeque<Integer>();
        while (l1 != null) {
            stack1.push(l1.val);
            l1 = l1.next;
        }
        while (l2 != null) {
            stack2.push(l2.val);
            l2 = l2.next;
        }
        int carry = 0;
        ListNode ans = null;
        while (!stack1.isEmpty() || !stack2.isEmpty() || carry != 0) {
            int a = stack1.isEmpty() ? 0 : stack1.pop();
            int b = stack2.isEmpty() ? 0 : stack2.pop();
            int cur = a + b + carry;
            carry = cur / 10;
            cur %= 10;
            ListNode curnode = new ListNode(cur);
            curnode.next = ans;
            ans = curnode;
        }
        return ans;
    }


    public static void main(String[] args) {
        LeetCode25_445 sol = new LeetCode25_445();

        ListNode listNode = new ListNode(7,
                new ListNode(2,
                        new ListNode(4,
                                new ListNode(3)
                        )
                )

        );

        ListNode listNode2 = new ListNode(5,
                new ListNode(6,
                        new ListNode(4)
                )

        );

//        System.out.println(sol.reverseList(listNode));
        System.out.println(sol.addTwoNumbers(listNode,listNode2));
    }

    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

}