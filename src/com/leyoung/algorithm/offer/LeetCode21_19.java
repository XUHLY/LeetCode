package com.leyoung.algorithm.offer;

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
class LeetCode21_19 {

    /**
     * 计算长度后删除
     *
     * @param head
     * @param n
     * @return
     */
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode current = head;

        int length = 0;
        while (current != null) {
            length++;
            current = current.next;
        }


        int currentIndex = 1;
        current = head;
        while (current != null) {

            // 删除的是第一个节点，直接返回
            if (length - n == 0) {
                return current.next;
            }

            if (length - n == currentIndex) {
                current.next = current.next.next;
            }

            current = current.next;
            currentIndex++;
        }

        return head;
    }


    /**
     * 双指针
     *
     * @param head
     * @param n
     * @return
     */
    public ListNode removeNthFromEnd2(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);

        ListNode first = head;
        ListNode second = dummy;

        // 先将first移动到第n + 1个为止
        for (int i = 0; i < n; i++) {
            first = first.next;
        }

        // 此时first second同时开始后移，当first走到最后一个元素时，second与first相距n，也就是要删除的节点的上一个节点
        while (first != null) {
            first = first.next;
            second = second.next;
        }

        second.next = second.next.next;
        return dummy.next;
    }

    public static void main(String[] args) {
        LeetCode21_19 sol = new LeetCode21_19();

        ListNode listNode = new ListNode(1,
                new ListNode(2,
                        new ListNode(3,
                                new ListNode(4,
                                        new ListNode(5)
                                )
                        )
                )

        );


//        System.out.println(sol.removeNthFromEnd(listNode, 2));
        System.out.println(sol.removeNthFromEnd2(listNode, 2));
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