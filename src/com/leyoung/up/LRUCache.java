package com.leyoung.up;


import java.util.HashMap;
import java.util.Map;

/**
 * @author huangliyang
 * @description 实现一个 LRU（Least Recently Used）缓存类，支持 get(key)
 * 和 put(key, value) 操作，要求时间复杂度均为 O(1)
 * 假设容量为2
 * put(1, 1), put(2, 2), get(1)	返回 1
 * get(3)（key不存在）	返回 -1
 * put(3, 3)（容量已满，淘汰key=2）
 * put(1, 10)（更新已有key）, get(1)	返回 10
 * @date 2026/9/10
 */
public class LRUCache {
    /**
     * 容器
     */
    Map<Integer, LinkedNode> cache;
    /**
     * 容量
     */
    int capacity;
    /**
     * 伪头结点
     */
    LinkedNode jockHead;
    /**
     * 伪尾结点
     */
    LinkedNode jockTail;

    public LRUCache(int capacity) {
        this.cache = new HashMap<>();
        this.jockHead = new LinkedNode();
        this.jockTail = new LinkedNode();

        jockHead.next = jockTail;
        jockTail.pre = jockHead;

        this.capacity = capacity;
    }

    public int get(int key) {
        if (!cache.containsKey(key)) {
            return -1;
        }

        toHead(cache.get(key));

        return cache.get(key).value;
    }

    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            LinkedNode exist = cache.get(key);
            exist.value = value;
            toHead(exist);
            return;
        }
        // 容量满，淘汰尾部
        if (cache.size() == capacity) {
            LinkedNode removedNode = removeTail();
            cache.remove(removedNode.key);
        }
        LinkedNode newNode = new LinkedNode(key, value);
        // 新建节点：直接插入头部，不要调用toHead！
        addNewNodeToHead(newNode);
        cache.put(key, newNode);
    }

    private LinkedNode removeTail() {
        LinkedNode currTail = jockTail.pre;
        LinkedNode tailPre = currTail.pre;

        tailPre.next = jockTail;
        jockTail.pre = tailPre;

        return currTail;
    }

    // 新增方法：全新节点插入头部
    private void addNewNodeToHead(LinkedNode node) {
        LinkedNode currHead = jockHead.next;
        node.pre = jockHead;
        node.next = currHead;
        jockHead.next = node;
        currHead.pre = node;
    }

    // toHead：仅用于【链表上已存在的节点】移动到头部
    private void toHead(LinkedNode node) {
        LinkedNode currHead = jockHead.next;
        LinkedNode currNext = node.next;
        LinkedNode currPre = node.pre;

        // 当前节点已经是最前面，无需移动
        if (currPre == jockHead) {
            return;
        }

        // 第一步：摘除原位置
        currPre.next = currNext;
        currNext.pre = currPre;

        // 第二步：插入到虚拟头后面
        jockHead.next = node;
        node.pre = jockHead;
        node.next = currHead;
        currHead.pre = node;
    }

    public static void main(String[] args) {
        LRUCache lru = new LRUCache(2);
        lru.put(1, 1);
        lru.put(2, 2);
        System.out.println(lru.get(1));//  1
        System.out.println(lru.get(3));// -1
        lru.put(3, 3);
        System.out.println(lru.get(2));// -1
        lru.put(1, 10);
        System.out.println(lru.get(1));// 10

    }
}
