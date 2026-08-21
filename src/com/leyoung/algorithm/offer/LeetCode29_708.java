package com.leyoung.algorithm.offer;

class LeetCode29_708 {

    public Node insert(Node head, int insertVal) {

        Node insertNode = new Node(insertVal);

        if (head == null) {
            insertNode.next = insertNode;
            return insertNode;
        }

        if (head.next == head) {
            head.next = insertNode;
            insertNode.next = head;
            return head;
        }



        Node curr = head;
        Node next = head.next;

        while (next != head) {

            if (insertVal >= curr.val && insertVal <= next.val) {
                break;
            }

            if (curr.val > next.val) {
                if (insertVal > curr.val || insertVal < next.val) {
                    break;
                }
            }

            curr = curr.next;
            next = next.next;
        }

        curr.next = insertNode;
        insertNode.next = next;
        return head;
    }

    public static void main(String[] args) {
        LeetCode29_708 sol = new LeetCode29_708();

        Node node = new Node(1);


        Node head = new Node(3,
                new Node(4,
                        node
                )

        );

        node.next = head;
        System.out.println(sol.insert(head,2));
    }

    static class Node {
        public int val;
        public Node next;

        public Node() {
        }

        public Node(int _val) {
            val = _val;
        }

        public Node(int _val, Node _next) {
            val = _val;
            next = _next;
        }
    }

}