package com.leyoung.algorithm.hot100;

import java.util.ArrayDeque;
import java.util.Deque;

class L70_155_MinStack {

    Deque<Integer> content;
    Deque<Integer> min;

    public L70_155_MinStack() {
        this.content = new ArrayDeque<>();
        this.min = new ArrayDeque<>();
    }

    public void push(int value) {
        content.push(value);
        min.push(Math.min(min.peek() == null ? value : min.peek(), value));
    }

    public void pop() {
        content.pop();
        min.pop();
    }

    public int top() {
        return content.peek();
    }

    public int getMin() {
        return min.peek();
    }

    public static void main(String[] args) {
        L70_155_MinStack minStack = new L70_155_MinStack();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        System.out.println(minStack.getMin());   //--> 返回 -3.
        minStack.pop();
        System.out.println(minStack.top());      //--> 返回 0.
        System.out.println(minStack.getMin());   //--> 返回 -2.
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */