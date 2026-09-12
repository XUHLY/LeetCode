package com.leyoung.algorithm.hot100;

class L23_19 {

    public ListNode removeNthFromEnd(ListNode head, int n) {

        if (head == null) {
            return null;
        }

        int len = 0;

        ListNode tmp = head;
        while (tmp != null) {
            len++;
            tmp = tmp.next;
        }

        if (len - n <= 0) {
            return head.next;
        }

        tmp = head;
        int idx = 0;
        while (tmp != null) {

            if (idx == len - n - 1) {
                tmp.next = tmp.next.next;
                break;
            }

            idx++;
            tmp = tmp.next;
        }
        return head;
    }

    public ListNode removeNthFromEnd1(ListNode head, int n) {
        if (head == null) {
            return null;
        }
        ListNode dummy = new ListNode(0,head);

        ListNode slow = dummy;
        ListNode fast = head;

        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        while (fast != null) {

            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;

        return dummy.next;
    }

    public static void main(String[] args) {
        L23_19 sol = new L23_19();

        ListNode listNode = new ListNode(1,
                new ListNode(2,
                        new ListNode(3,
                                new ListNode(4,
                                        new ListNode(5))
                        )
                )

        );

        ListNode listNode2 = new ListNode(1,
                new ListNode(3,
                        new ListNode(4)
                )

        );


//        System.out.println(sol.removeNthFromEnd(listNode, 2));
        System.out.println(sol.removeNthFromEnd1(listNode, 2));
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