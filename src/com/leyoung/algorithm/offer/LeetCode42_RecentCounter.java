package com.leyoung.algorithm.offer;

import java.util.ArrayDeque;
import java.util.Deque;

class LeetCode42_RecentCounter {

    Deque<Integer> deque;

    public LeetCode42_RecentCounter() {
        deque = new ArrayDeque<>();
    }
    
    public int ping(int t) {
        deque.add(t);

        for (Integer time : deque) {
            if (time == t - 3000) {
                break;
            }

            if (time < t - 3000) {
                deque.remove();
            }
        }

        return deque.size();

    }

    public int ping2(int t) {
        deque.offer(t);

        while (deque.peek() < t-3000) {
            deque.poll();
        }

        return deque.size();

    }

    public static void main(String[] args) {
        LeetCode42_RecentCounter recentCounter = new LeetCode42_RecentCounter();
        recentCounter.ping(1);     // requests = [1]，范围是 [-2999,1]，返回 1
        recentCounter.ping(100);   // requests = [1, 100]，范围是 [-2900,100]，返回 2
        recentCounter.ping(3001);  // requests = [1, 100, 3001]，范围是 [1,3001]，返回 3
        recentCounter.ping(3002);  // requests = [1, 100, 3001, 3002]，范围是 [2,3002]，返回 3
    }
}