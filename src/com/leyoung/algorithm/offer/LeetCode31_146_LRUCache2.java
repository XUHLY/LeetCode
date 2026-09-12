package com.leyoung.algorithm.offer;

import java.util.HashMap;
import java.util.Map;

/**
 * 官解   map + 双向链表
 */
class LeetCode31_146_LRUCache2 {

    static class LinkListNode {
        public Integer key;
        public Integer val;
        public LinkListNode pre;
        public LinkListNode next;

        public LinkListNode(Integer val, LinkListNode pre, LinkListNode next) {
            this.val = val;
            this.pre = pre;
            this.next = next;
        }

        public LinkListNode(Integer key, Integer val) {
            this.key = key;
            this.val = val;
        }

        public LinkListNode(Integer val) {
            this.val = val;
        }

        public LinkListNode() {
        }
    }

    Map<Integer, LinkListNode> cache = new HashMap<>();

    int capacity;

    LinkListNode head_jock;
    LinkListNode tail_jock;

    public LeetCode31_146_LRUCache2(int capacity) {
        this.capacity = capacity;

        // 初始化伪头 尾节点 并相连 方便后续操作
        head_jock = new LinkListNode(0);
        tail_jock = new LinkListNode(0);
        head_jock.next = tail_jock;
        tail_jock.pre = head_jock;
    }

    public int get(int key) {
        if (!cache.containsKey(key)) {
            return -1;
        }

        toHead(cache.get(key));

        return cache.get(key).val;
    }


    public void put(int key, int value) {
        if (cache.size() == capacity && !cache.containsKey(key)) {
            LinkListNode removedNode = removeTail();
            cache.remove(removedNode.key);
        }

        LinkListNode exist = cache.get(key);
        if (exist != null) {
            exist.val = value;
            toHead(exist);
        } else {
            LinkListNode newNode = new LinkListNode(key,value);
            toHead(newNode);
            cache.put(key, newNode);
        }
    }

    private LinkListNode removeTail() {
        LinkListNode currTail = tail_jock.pre;
        LinkListNode tailPre = currTail.pre;

        tailPre.next = tail_jock;
        tail_jock.pre = tailPre;

        return currTail;
    }


    private void toHead(LinkListNode node) {
        LinkListNode currHead = head_jock.next;
        LinkListNode currNext = node.next;
        LinkListNode currPre = node.pre;

        // 当前只有一个元素，无需移动
        if (currNext == tail_jock && currPre == head_jock) {
            return;
        }


        // 当前节点  伪头结点和原头节点 中间相连    相当与移到头
        head_jock.next = node;

        node.pre = head_jock;
        node.next = currHead;
        currHead.pre = node;

        // 当前节点移动走后重新连起来
        if (currNext != null && currPre != null) {
            currNext.pre = currPre;
            currPre.next = currNext;
        }

    }

    public static void main(String[] args) {
        LeetCode31_146_LRUCache2 obj = new LeetCode31_146_LRUCache2(2);
        obj.put(1, 1);
        System.out.println("null");
        obj.put(2, 2);
        System.out.println("null");
        System.out.println(obj.get(1));
        obj.put(3, 3);
        System.out.println("null");
        System.out.println(obj.get(2));
        obj.put(4, 4);
        System.out.println("null");
        System.out.println(obj.get(1));
        System.out.println(obj.get(3));
        System.out.println(obj.get(4));

//        LeetCode31_146_LRUCache2 obj = new LeetCode31_146_LRUCache2(2);
//        System.out.println(obj.get(2));
//
//        obj.put(2, 6);
//        System.out.println("null");
//
//        System.out.println(obj.get(1));
//
//        obj.put(1, 5);
//        System.out.println("null");
//
//        obj.put(1, 2);
//        System.out.println("null");
//
//
//        System.out.println(obj.get(1));
//        System.out.println(obj.get(2));

    }

    public int maxDepth(LeetCode46_199.TreeNode root) {
        return root == null ? 0
                : Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
    }

}