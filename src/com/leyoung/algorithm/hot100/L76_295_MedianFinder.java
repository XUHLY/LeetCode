package com.leyoung.algorithm.hot100;

import java.util.Comparator;
import java.util.PriorityQueue;

class L76_295_MedianFinder {

    PriorityQueue<Integer> min;
    PriorityQueue<Integer> max;

    public L76_295_MedianFinder() {
        // 大的数正序 用小顶多 ！！！
        max = new PriorityQueue<>();
        // 小的数倒序 用大顶堆 ！！！
        min = new PriorityQueue<>(Comparator.comparingInt(e -> -e));
    }

    public void addNum(int num) {
        if (min.isEmpty() || num <= min.peek()) {
            min.offer(num);
            if (min.size() > max.size() + 1) {
                max.offer(min.poll());
            }
        } else {
            max.offer(num);
            if (max.size() > min.size()) {
                min.offer(max.poll());
            }
        }
    }

    public double findMedian() {
        if (min.size() > max.size()) {
            // 奇数
            return min.peek();
        } else {
            // 偶数
            return (min.peek() + max.peek()) / 2.0;
        }
    }


    public static void main(String[] args) {
        L76_295_MedianFinder medianFinder = new L76_295_MedianFinder();
//        medianFinder.addNum(1);    // arr = [1]
//        medianFinder.addNum(2);    // arr = [1, 2]
//        System.out.println(medianFinder.findMedian()); // 返回 1.5 ((1 + 2) / 2)
//        medianFinder.addNum(3);    // arr[1, 2, 3]
//        System.out.println(medianFinder.findMedian()); // return 2.0

        medianFinder.addNum(-1);
        medianFinder.addNum(-2);
        medianFinder.addNum(-3);
        medianFinder.addNum(-4);
        medianFinder.addNum(-5);
        System.out.println(medianFinder.findMedian());

//        medianFinder.addNum(1);
//        medianFinder.addNum(2);
//        medianFinder.addNum(3);
//        System.out.println(medianFinder.findMedian());

    }
}