package com.leyoung.up;

/**
 * @author huangliyang
 * @description
 * @date 2026/9/10
 */
public class LinkedNode {
    public Integer key;

    public Integer value;

    public LinkedNode pre;

    public LinkedNode next;


    public LinkedNode() {
    }

    public LinkedNode(Integer key, Integer value) {
        this.key = key;
        this.value = value;
    }

    public Integer getKey() {
        return key;
    }

    public void setKey(Integer key) {
        this.key = key;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public LinkedNode getPre() {
        return pre;
    }

    public void setPre(LinkedNode pre) {
        this.pre = pre;
    }

    public LinkedNode getNext() {
        return next;
    }

    public void setNext(LinkedNode next) {
        this.next = next;
    }
}
