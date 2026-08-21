package com.leyoung.algorithm.offer;

import java.util.*;

class LeetCode30_380_RandomizedSet {


    List<Integer> nums;

    public Map<Integer, Integer> map;
    Random random;

    /**
     * Initialize your data structure here.
     */
    public LeetCode30_380_RandomizedSet() {
        nums = new ArrayList<>();
        map = new HashMap<>();
        random = new Random();
    }

    /**
     * Inserts a value to the set. Returns true if the set did not already contain the specified element.
     */
    public boolean insert(int val) {
        if (map.containsKey(val)) {
            return false;
        }
        nums.add(val);
        map.put(val, nums.size() - 1);

        return true;
    }

    /**
     * Removes a value from the set. Returns true if the set contained the specified element.
     */
    public boolean remove(int val) {
        Integer existIdx = map.get(val);
        if (existIdx == null) {
            return false;
        }


        int lastIdx = nums.size() - 1;
        Integer lastEle = nums.get(lastIdx);

        nums.set(existIdx, lastEle);
        map.put(lastEle, existIdx);

        nums.remove(lastIdx);
        map.remove(val);
        return true;
    }

    /**
     * Get a random element from the set.
     */
    public int getRandom() {
        return nums.get(random.nextInt(nums.size()));
    }

    public static void main(String[] args) {
        LeetCode30_380_RandomizedSet obj = new LeetCode30_380_RandomizedSet();
        System.out.println(obj.insert(0));
        System.out.println(obj.remove(0));
        System.out.println(obj.insert(-1));
        System.out.println(obj.remove(0));
        System.out.println(obj.getRandom());
        System.out.println(obj.getRandom());
        System.out.println(obj.getRandom());
        System.out.println(obj.getRandom());
        System.out.println(obj.getRandom());
        System.out.println(obj.getRandom());
        System.out.println(obj.getRandom());
        System.out.println(obj.getRandom());
        System.out.println(obj.getRandom());
        System.out.println(obj.getRandom());
    }
}
