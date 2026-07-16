package com.ojash.stackqueue.stack.arrays;

import com.ojash.stackqueue.stack.CustomStackException;

import java.util.Random;

public class Test {
    public static void main(String[] args) throws CustomStackException {
        CustomStack stack = new DynamicStack(10);
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            try {
                stack.push(i + random.nextInt(100));
            } catch (CustomStackException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Stack contents: " + stack);
        stack.push(234);
        System.out.println("Stack contents: " + stack);

        while (!stack.isEmpty()) {
            System.out.println("Popped: " + stack.pop());
        }
        System.out.println("Stack size after popping: " + stack.size());

        stack.push(34);
        System.out.println("Stack contents after pushing: " + stack.size());
    }
}
