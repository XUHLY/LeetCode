package com.leyoung.algorithm.offer;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

class LeetCode41_346_MovingAverage {

    public Queue<Integer> queue;
    public int moveCount;
    public int sum = 0;

    /**
     * Initialize your data structure here.
     */
    public LeetCode41_346_MovingAverage(int size) {
        moveCount = size;
        queue = new ArrayDeque<>();
    }

    public double next(int val) {
        if (queue.size() == moveCount) {
            Integer remove = queue.remove();
            sum -= remove;
        }
        queue.add(val);
        sum += val;

        return (double) sum / queue.size();
    }
}