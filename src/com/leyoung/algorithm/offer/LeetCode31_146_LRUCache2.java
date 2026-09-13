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
        if (cache.containsKey(key)) {
            LinkListNode exist = cache.get(key);
            exist.val = value;
            toHead(exist);
            return;
        }
        // 容量满，淘汰尾部
        if (cache.size() == capacity) {
            LinkListNode removedNode = removeTail();
            cache.remove(removedNode.key);
        }
        LinkListNode newNode = new LinkListNode(key, value);
        // 新建节点：直接插入头部，不要调用toHead！
        addNewNodeToHead(newNode);
        cache.put(key, newNode);
    }

    private LinkListNode removeTail() {
        LinkListNode currTail = tail_jock.pre;
        LinkListNode tailPre = currTail.pre;

        tailPre.next = tail_jock;
        tail_jock.pre = tailPre;

        return currTail;
    }

    // 新增方法：全新节点插入头部
    private void addNewNodeToHead(LinkListNode node) {
        LinkListNode currHead = head_jock.next;
        node.pre = head_jock;
        node.next = currHead;
        head_jock.next = node;
        currHead.pre = node;
    }

    // toHead：仅用于【链表上已存在的节点】移动到头部
    private void toHead(LinkListNode node) {
        LinkListNode currHead = head_jock.next;
        LinkListNode currNext = node.next;
        LinkListNode currPre = node.pre;

        // 当前节点已经是最前面，无需移动
        if (currPre == head_jock) {
            return;
        }

        // 第一步：摘除原位置
        currPre.next = currNext;
        currNext.pre = currPre;

        // 第二步：插入到虚拟头后面
        head_jock.next = node;
        node.pre = head_jock;
        node.next = currHead;
        currHead.pre = node;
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
}
