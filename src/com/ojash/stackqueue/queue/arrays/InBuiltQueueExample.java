package com.ojash.stackqueue.queue.arrays;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class InBuiltQueueExample {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<String>();
        queue.add("Hello");

        // double ended queue
        Deque<Integer> integerQueue = new LinkedList<>();
        integerQueue.addFirst(2);
        integerQueue.addLast(3);
        integerQueue.add(23);


        System.out.println(integerQueue);
    }
}
