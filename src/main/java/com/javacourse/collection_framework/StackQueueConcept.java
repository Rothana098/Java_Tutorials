package com.javacourse.collection_framework;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Queue;

public class StackQueueConcept {
    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);
        stack.push(3);
        stack.push(9);
        stack.push(24);
        System.out.println(stack);
        System.out.println(stack.peek());
        System.out.println(stack.poll());
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(2);
        queue.offer(3);
        queue.offer(56);
        queue.offer(21);
        System.out.println(queue);
        System.out.println(queue.peek());
        System.out.println(queue.poll());
        Queue<Integer> pq = new PriorityQueue<>();
        pq.offer(21);
        pq.offer(23);
        pq.offer(45);
        pq.offer(32);
        System.out.println(pq);
//        System.out.println(pq.peek());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
    }
}
