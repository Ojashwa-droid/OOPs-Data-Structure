package com.ojash.stackqueue.queue.linkedlist;

import java.util.*;

public class Test {
    public static void main(String[] args) {
//        Queue<Integer> queue1 = new LinkedList<>();
//        queue1.add(1);
//        queue1.add(2);
//        queue1.add(3);
//        System.out.println(queue1);
//        System.out.println(queue1.remove());
//        Collections.reverse((List<?>) queue1);
//        System.out.println(queue1);
//        System.out.println(queue1.peek());

        CustomLinkedListQueue queue = new CustomLinkedListQueue();
        Random random = new Random();


        for (int i = 0; i < 10; i++) {
            queue.insert(random.nextInt(100));
        }

        System.out.println(queue);

        while (!queue.isEmpty()) {
            System.out.println("Removed item: "+ queue.remove());
        }

        System.out.println(queue);
        queue.insert(100);
        queue.insert(200);
        queue.insert(300);

        System.out.println("Peeked item: " + queue.peek());

        System.out.println(queue);

    }
}
