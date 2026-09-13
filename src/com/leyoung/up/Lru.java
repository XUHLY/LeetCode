package com.leyoung.up;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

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
public class Lru {
    /**
     * 容器
     */
    Map<Integer, LinkedNode> con;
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

    public Lru(int capacity) {
        this.con = new HashMap<>();
        this.jockHead = new LinkedNode();
        this.jockTail = new LinkedNode();

        jockHead.next = jockTail;
        jockTail.pre = jockHead;

        this.capacity = capacity;
    }

    public void put(Integer key, Integer val) {
        if (con.size() == capacity && !con.containsKey(key)) {
            removeTail();
        }

        LinkedNode curr = con.get(key);
        if (Objects.nonNull(curr)) {
            // 更新已有key
            curr.value = val;
            // 最近访问 移到头节点
            toHead(curr);
        } else {
            LinkedNode newNode = new LinkedNode(key, val);
            // 新入元素移到头节点
            toHead(newNode);
            con.put(key, newNode);
        }
    }

    public Integer get(Integer key) {
        if (!con.containsKey(key)) {
            return -1;
        }
        LinkedNode curr = con.get(key);
        // 最近访问 移到头节点
        toHead(curr);
        return curr.value;
    }

    private void removeTail() {
        LinkedNode realTail = jockTail.pre;
        con.remove(realTail.key);

        // 尾节点的前一个节点
        LinkedNode tailPre = realTail.pre;

        // 通过连接原来尾节点的前一个节点 和 伪为节点 达到删除尾节点的目的
        jockTail.pre = tailPre;
        tailPre.next = jockTail;

    }

    private void toHead(LinkedNode node) {
        LinkedNode currHead = jockHead.next;
        LinkedNode currNext = node.next;
        LinkedNode currPre = node.pre;

        if (currNext == jockTail && currPre == jockHead) {
            // 当前只有一个元素  无需移动
            return;
        }

        if (currNext != null && currPre != null) {
            currPre.next = currNext;
            currNext.pre = currPre;
        }

        // 当前节点移到头节点
        jockHead.next = node;
        node.next = currHead;
        currHead.pre = node;
        node.pre = jockHead;



        /*LinkedNode currPre = node.pre;
        LinkedNode currNext = node.next;

        LinkedNode headNext = jockHead.next;


        if (currPre == null || currNext == null) {
            // 头尾节点都还为空，说明是新加节点，直接放到头
            jockHead.next = node;
            node.next = headNext;

            headNext.pre = node;
            node.pre = jockHead;
            return;
        }

        // 已有节点移到头部
        jockHead.next = node;
        node.next = headNext;
        headNext.pre = node;
        node.pre = jockHead;

        currPre.next = currNext;
        currNext.pre = currPre;*/
    }


    public static void main(String[] args) {
        Lru lru = new Lru(2);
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
