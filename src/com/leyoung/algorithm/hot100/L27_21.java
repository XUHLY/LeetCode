package com.leyoung.algorithm.hot100;

class L27_21 {

    /**
     * 迭代法
     */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode node1 = list1;
        ListNode node2 = list2;

        // 结果给个伪头节点
        ListNode result = new ListNode(-1);
        ListNode tmp = result;


        while (node1 != null || node2 != null) {
            // 任何一个走完，后续就无需再走，直接连接到结果集中，因为本身都是升序的
            if (node1 == null) {
                tmp.next = node2;
                break;
            }

            if (node2 == null) {
                tmp.next = node1;
                break;
            }

            if (node1.val <= node2.val) {
                tmp.next = node1;

                node1 = node1.next;
            } else {
                tmp.next = node2;

                node2 = node2.next;
            }

            tmp = tmp.next;
        }

        return result.next;
    }


    /**
     * 递归
     */
    public ListNode mergeTwoLists2(ListNode list1, ListNode list2) {

        if (list1 == null) {
            return list2;
        }

        if (list2 == null) {
            return list1;
        }

        if (list1.val <= list2.val) {
            ListNode minNode = mergeTwoLists2(list1.next, list2);
            list1.next = minNode;
            return list1;
        } else {
            ListNode minNode = mergeTwoLists2(list1, list2.next);
            list2.next = minNode;
            return list2;
        }
    }


    public static void main(String[] args) {
        L27_21 sol = new L27_21();

        ListNode listNode = new ListNode(1,
                new ListNode(2,
                        new ListNode(4
                        )
                )

        );

        ListNode listNode2 = new ListNode(1,
                new ListNode(3,
                        new ListNode(4)
                )

        );


        System.out.println(sol.mergeTwoLists(listNode, listNode2));
        System.out.println(sol.mergeTwoLists2(listNode, listNode2));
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