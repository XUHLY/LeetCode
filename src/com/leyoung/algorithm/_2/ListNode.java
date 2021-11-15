package com.leyoung.algorithm._2;

/**
 * @author XT
 */
public class ListNode {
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