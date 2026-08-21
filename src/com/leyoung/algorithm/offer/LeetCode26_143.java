package com.leyoung.algorithm.offer;

import java.util.ArrayList;
import java.util.List;

class LeetCode26_143 {

    public void reorderList(ListNode head) {

        // 各节点按原顺序放到数组中
        ListNode[] la = new ListNode[50000];

        ListNode point = head;
        int len = 0;

        while (point != null) {
            la[len++] = point;
            point = point.next;
        }


        ListNode tmp = la[0];
        for (int i = 1; i < len; i++) {
            ListNode curr = null;

            if ((i & 1) == 0) {
                // 偶数  原位置不变
                curr = la[i / 2];
            } else {
                // 奇数 需按公式排位
                curr = la[len - 1 - (i / 2)];
            }

            curr.next = null;

            tmp.next = curr;
            tmp = tmp.next;
        }
    }


    public void reorderList2(ListNode head) {

        // 各节点按原顺序放到数组中
        ListNode[] la = new ListNode[50000];

        ListNode point = head;
        int len = 0;

        while (point != null) {
            la[len++] = point;
            point = point.next;
        }


        ListNode tmp;
        for (int i = 0; i < len / 2; i++) {
            ListNode current = la[i];
            // 记录当前的下一个节点
            tmp = current.next;
            current.next = la[len - 1 - i];
            current.next.next = tmp;
        }

    }

    public void reorderList3(ListNode head) {
        if (head == null) {
            return;
        }
        List<ListNode> list = new ArrayList<ListNode>();
        ListNode node = head;
        while (node != null) {
            list.add(node);
            node = node.next;
        }
        int i = 0, j = list.size() - 1;
        while (i < j) {
            list.get(i).next = list.get(j);
            i++;
            if (i == j) {
                break;
            }
            list.get(j).next = list.get(i);
            j--;
        }
        list.get(i).next = null;
    }

    public static void main(String[] args) {
        LeetCode26_143 sol = new LeetCode26_143();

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
        sol.reorderList2(listNode);
        System.out.println(listNode);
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