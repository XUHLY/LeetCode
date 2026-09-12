package com.leyoung.algorithm.offer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 自己实现的  超时
 */
class LeetCode31_146_LRUCache {
    Map<Integer, Integer> dataMap = new HashMap<>();

    List<Integer> list;

    int capacity;

    public LeetCode31_146_LRUCache(int capacity) {
        this.capacity = capacity;
        list = new ArrayList<>();
    }

    public int get(int key) {
        if (!dataMap.containsKey(key)) {
            return -1;
        }
        list.remove(Integer.valueOf(key));
        list.add(0, key);
        return dataMap.get(key);
    }

    public void put(int key, int value) {
        if (dataMap.size() == capacity && !dataMap.containsKey(key)) {
            Integer lruKey = list.get(list.size() - 1);
            list.remove(lruKey);
            dataMap.remove(lruKey);
        }

        if (dataMap.containsKey(key)) {
            list.remove(Integer.valueOf(key));
            dataMap.remove(key);
        }
        dataMap.put(key, value);
        list.add(0, key);
    }

    public static void main(String[] args) {
//        LRUCache obj = new LRUCache(2);
//        obj.put(1, 1);
//        System.out.println("null");
//        obj.put(2, 2);
//        System.out.println("null");
//        System.out.println(obj.get(1));
//        obj.put(3, 3);
//        System.out.println("null");
//        System.out.println(obj.get(2));
//        obj.put(4, 4);
//        System.out.println("null");
//        System.out.println(obj.get(1));
//        System.out.println(obj.get(3));
//        System.out.println(obj.get(4));

        LeetCode31_146_LRUCache obj = new LeetCode31_146_LRUCache(2);
        System.out.println(obj.get(2));

        obj.put(2, 6);
        System.out.println("null");

        System.out.println(obj.get(1));

        obj.put(1, 5);
        System.out.println("null");

        obj.put(1, 2);
        System.out.println("null");



        System.out.println(obj.get(1));
        System.out.println(obj.get(2));

    }
}