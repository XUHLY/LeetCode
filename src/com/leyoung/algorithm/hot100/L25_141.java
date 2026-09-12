package com.leyoung.algorithm.hot100;

import java.util.HashMap;
import java.util.Map;

class L25_141 {

    /**
     * 哈希表记录
     */
    public boolean hasCycle(ListNode head) {

        Map<ListNode, Integer> map = new HashMap<>();

        ListNode tmp = head;
        while (tmp != null) {
            if (map.containsKey(tmp)) {
                return true;
            }
            map.put(tmp, 1);
            tmp = tmp.next;
        }

        return false;
    }

    /**
     * 快慢指针
     */
    public boolean hasCycle1(ListNode head) {
        if (head == null || head.next == null) {
            return false;
        }
        ListNode slow = head.next;
        ListNode fast = slow.next;
        while (slow != null && fast != null && fast.next != null) {
            if (slow == fast) {
                return true;
            }
            slow = slow.next;
            fast = fast.next.next;
        }

        return false;
    }


    public static void main(String[] args) {
        L25_141 sol = new L25_141();

        ListNode sNode = new ListNode(-4);
        ListNode nodePre = new ListNode(2,
                new ListNode(0,
                        new ListNode(-4, sNode)
                )
        );
        sNode.next = nodePre;

        ListNode listNode = new ListNode(3, nodePre);

//        System.out.println(sol.hasCycle(listNode));
        System.out.println(sol.hasCycle1(listNode));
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