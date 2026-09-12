package com.leyoung.algorithm.hot100;

import java.util.HashSet;
import java.util.Set;

class L26_142 {

    /**
     * 哈希表记录
     */
    public ListNode detectCycle(ListNode head) {

        Set<ListNode> exist = new HashSet<>();

        ListNode tmp = head;
        while (tmp != null) {
            if (exist.contains(tmp)) {
                return tmp;
            }
            exist.add(tmp);
            tmp = tmp.next;
        }

        return null;
    }

    /**
     * 快慢指针
     */
    public ListNode detectCycle1(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }
        ListNode slow = head;
        ListNode fast = head;
        while (slow != null && fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            // slow 与 fast 相遇的节点可能是入环节点，也可能是入环节点的上一个节点
            // 需要从head 与slow比较获取真正的入环节点
            if (slow == fast) {
                ListNode ptr = head;
                while (ptr != slow) {
                    ptr = ptr.next;
                    slow = slow.next;
                }
                return ptr;
            }

        }

        return null;
    }


    public static void main(String[] args) {
        L26_142 sol = new L26_142();

        ListNode sNode = new ListNode(-4);
        ListNode nodePre = new ListNode(2,
                new ListNode(0,
                        new ListNode(-4, sNode)
                )
        );
        sNode.next = nodePre;

        ListNode listNode = new ListNode(3, nodePre);

//        System.out.println(sol.detectCycle(listNode));
        System.out.println(sol.detectCycle1(listNode));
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