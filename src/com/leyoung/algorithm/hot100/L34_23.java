package com.leyoung.algorithm.hot100;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode() {}
 * ListNode(int val) { this.val = val; }
 * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class L34_23 {

    /**
     * 优先级队列（小顶堆） + 重新链接
     */
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }

        Queue<ListNode> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a.val));

        for (ListNode listNode : lists) {
            if (listNode == null) {
                continue;
            }
            ListNode tmp = listNode;
            while (tmp != null) {
                queue.offer(tmp);
                tmp = tmp.next;
            }
        }

        ListNode result = queue.poll();
        ListNode tmp = result;

        while (!queue.isEmpty()) {
            ListNode next = queue.poll();
            next.next = null;
            tmp.next = next;
            tmp = tmp.next;
        }

        return result;
    }


    public class ListNode {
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