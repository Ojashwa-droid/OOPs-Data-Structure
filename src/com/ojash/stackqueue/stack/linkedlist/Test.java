package com.ojash.stackqueue.stack.linkedlist;

import java.util.Random;

public class Test {
    public static void main(String[] args) {
        CustomLinkedListStack stack = new CustomLinkedListStack();
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            stack.push(i + random.nextInt(100));
        }
        stack.push(-110);
        System.out.println(stack.toString());

        System.out.println("TOS: " + stack.peek());

        System.out.println("Popped: " + stack.pop());
        System.out.println(stack.toString());

        System.out.println("Is empty: " + stack.isEmpty());
        System.out.println("Size: " + stack.size());

    }
}
