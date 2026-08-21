package com.leyoung.algorithm.offer;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

class LeetCode24_206 {

    /**
     * 栈存法
     * @param head
     * @return
     */
    public ListNode reverseList(ListNode head) {

        if (head == null) {
            return null;
        }

        Deque<ListNode> qeque = new ArrayDeque<>();


        ListNode a = head;
        while (a != null) {
            qeque.push(a);
            a = a.next;
        }


        ListNode first = qeque.pop();
        ListNode result = first;
        for (ListNode node : qeque) {
            node.next = null;
            first.next = node;
            first = first.next;
        }

        return result;
    }


    /**
     * 迭代法
     * @param head
     * @return
     */
    public ListNode reverseList2(ListNode head) {

        // 临时记录前一个节点
        ListNode preNode = null;
        ListNode current = head;

        while (current != null) {
            ListNode tmp = preNode;

            preNode = current;

            current = current.next;

            preNode.next = tmp;
        }


        return preNode;
    }

    public static void main(String[] args) {
        LeetCode24_206 sol = new LeetCode24_206();

        ListNode listNode = new ListNode(1,
                new ListNode(2,
                        new ListNode(3,
                                new ListNode(4,
                                        new ListNode(5)
                                )
                        )
                )

        );


//        System.out.println(sol.reverseList(listNode));
        System.out.println(sol.reverseList2(listNode));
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