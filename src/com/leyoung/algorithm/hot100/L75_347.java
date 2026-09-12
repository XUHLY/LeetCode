package com.leyoung.algorithm.hot100;

import java.util.*;

class L75_347 {
    /**
     * hash + 大顶堆
     */
    public int[] topKFrequent(int[] nums, int k) {
        if (k >= nums.length) {
            return nums;
        }

        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> priorityQueue =
                new PriorityQueue<>(Comparator.comparingInt(e -> -e.getValue()));
        priorityQueue.addAll(map.entrySet());

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = priorityQueue.poll().getKey();
        }

        return result;
    }


    /**
     * 优化
     * hash + 小顶堆
     * 且堆内用数组记录
     */
    public int[] topKFrequent1(int[] nums, int k) {
        if (k >= nums.length) {
            return nums;
        }

        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<int[]> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(e -> e[1]));

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            Integer key = entry.getKey();
            Integer value = entry.getValue();
            // 小顶堆达到 k 个数量比较大小替换
            if (priorityQueue.size() == k) {
                if (priorityQueue.peek()[1] < value) {
                    priorityQueue.poll();
                    priorityQueue.offer(new int[]{key, value});
                }
                continue;
            }
            priorityQueue.offer(new int[]{key, value});
        }


        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = priorityQueue.poll()[0];
        }

        return result;
    }

    public static void main(String[] args) {
        L75_347 sol = new L75_347();
        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2))); // [1,2]
        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1}, 1))); // [1]
        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1, 2, 1, 2, 1, 2, 3, 1, 3, 2}, 2))); //[1,2]
    }
}