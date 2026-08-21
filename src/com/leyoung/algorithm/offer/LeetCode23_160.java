package com.leyoung.algorithm.offer;

import sun.plugin2.ipc.IPCFactory;

import java.util.HashSet;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode(int x) {
 * val = x;
 * next = null;
 * }
 * }
 */
class LeetCode23_160 {

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        ListNode a = headA;
        ListNode b = headB;

        if (a == null || b == null) {
            return null;
        }


        HashSet<ListNode> exist = new HashSet<>();
        while (a != null) {
            exist.add(a);
            a = a.next;
        }



        while (b != null) {
            if (exist.contains(b)) {
                return b;
            }
            b = b.next;
        }

        return null;
    }


    public ListNode getIntersectionNode2(ListNode headA, ListNode headB) {

        ListNode a = headA;
        ListNode b = headB;

        if (a == null || b == null) {
            return null;
        }

        while (a != null || b != null) {

            if (a == b) {
                return a;
            }

            if (a != null) {
                a = a.next;
            }else {
                a = headB;
            }

            if (b != null) {
                b = b.next;
            }else {
                b = headA;
            }
        }

        return null;
    }


    /**
     *
     * @param headA
     * @param headB
     * @return
     */
    public ListNode getIntersectionNode3(ListNode headA, ListNode headB) {

        if (headA == null || headB == null) {
            return null;
        }

        ListNode a = headA;
        ListNode b = headB;

        // 链表 headA 和 headB 的长度分别是 m 和 n。假设链表 headA 的不相交部分有 a 个节点，链表 headB 的不相交部分有 b 个节点，
        // 两个链表相交的部分有 c 个节点，则有 a+c=m，b+c=n。
        //如果 a=b，则两个指针会同时到达两个链表相交的节点，此时返回相交的节点；
        //如果 a != b，则指针 pA 会遍历完链表 headA，指针 pB 会遍历完链表 headB，两个指针不会同时到达链表的尾节点，
        // 然后指针 pA 移到链表 headB 的头节点，指针 pB 移到链表 headA 的头节点，然后两个指针继续移动，
        // 在指针 pA 移动了 a+c+b 次、指针 pB 移动了 b+c+a 次之后，两个指针会同时到达两个链表相交的节点，
        // 该节点也是两个指针第一次同时指向的节点，此时返回相交的节点。

        // 通过交换头结点，达到了a b 都指向了 相交节点 前 个数一样的节点
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        }
        return null;
    }

    public static void main(String[] args) {
        LeetCode23_160 sol = new LeetCode23_160();

        ListNode listNode = new ListNode(1,
                new ListNode(9,
                        new ListNode(1,
                                new ListNode(2,
                                        new ListNode(4)
                                )
                        )
                )

        );

        ListNode listNode2 = new ListNode(3,
                new ListNode(2,
                        new ListNode(4
                        )
                )

        );


        System.out.println(sol.getIntersectionNode(listNode, listNode2));
    }

    public static class ListNode {

        int val;

        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}