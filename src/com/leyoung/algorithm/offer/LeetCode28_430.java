package com.leyoung.algorithm.offer;

class LeetCode28_430 {

    public Node flatten(Node head) {
        dfs(head);
        return head;
    }

    Node dfs(Node node) {
        // 当前节点
        Node current = node;
        // 记录链表最后一个几点
        Node last = null;
        while (current != null) {
            Node next = current.next;

            // 如果有子节点  需要先处理子节点
            if (current.child != null) {
                Node childLast = dfs(current.child);
                next = current.next;

                // 将node与child相连
                current.next = current.child;
                current.child.prev = current;

                // 若next不为空  将其于child尾部相连
                if (next != null) {
                    childLast.next = next;
                    next.prev = childLast;
                }

                // 当前节点 子节点置空
                current.child = null;
                last = childLast;
            } else {
                last = current;
            }
            current = next;
        }
        return last;

    }


    public static void main(String[] args) {
        LeetCode28_430 sol = new LeetCode28_430();

//        ListNode listNode = new ListNode(1,
//                new ListNode(2,
//                        new ListNode(3,
//                                new ListNode(4)
//                        )
//                )
//
//        );
//
//        ListNode listNode2 = new ListNode(5,
//                new ListNode(6,
//                        new ListNode(4)
//                )
//
//        );

//        sol.reorderList(listNode);
        ;
//        System.out.println(sol.isPalindrome(listNode));
    }

    public static class Node {
        public int val;
        public Node prev;
        public Node next;
        public Node child;
    }

}