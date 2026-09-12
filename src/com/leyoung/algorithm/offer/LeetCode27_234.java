package com.leyoung.algorithm.offer;


class LeetCode27_234 {

    public boolean isPalindrome(ListNode head) {

        // 快慢指针找到中点
        ListNode slow = head, quick = head;

        while (quick.next != null && quick.next.next != null) {
            slow = slow.next;
            quick = quick.next.next;
        }

        // 反转后半部分链表
        ListNode secondHalf = rever(slow.next);

        ListNode pre = head;
        ListNode back = secondHalf;
        boolean result = true;
        while (result && back != null) {
            if (pre.val != back.val) {
                // 两者同步移动比较  遇到不同的代表不是回文
                result = false;
            }

            // 前半部分  后半部分同时后移动
            pre = pre.next;
            back = back.next;
        }

        // 后半部分反转回来
        rever(secondHalf);

        return result;
    }

    private ListNode rever(ListNode head) {

        ListNode prev = null, curr = head;

        while (curr != null) {
            // 临时记录下一个节点
            ListNode nextTemp = curr.next;

            // 当前节点指向前一个节点 完成反转
            curr.next = prev;

            // 前一个节点指向当前节点  给下轮使用
            prev = curr;

            // 当前节点后移
            curr = nextTemp;
        }

        return prev;
    }


    public static void main(String[] args) {
        LeetCode27_234 sol = new LeetCode27_234();

        ListNode listNode = new ListNode(1,
                new ListNode(2,
                        new ListNode(3,
                                new ListNode(4)
                        )
                )

        );

        ListNode listNode2 = new ListNode(5,
                new ListNode(6,
                        new ListNode(4)
                )

        );

//        sol.reorderList(listNode);
        ;
        System.out.println(sol.isPalindrome(listNode));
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