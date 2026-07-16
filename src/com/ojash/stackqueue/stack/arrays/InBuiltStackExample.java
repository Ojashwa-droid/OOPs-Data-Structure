package com.ojash.stackqueue.stack.arrays;

import java.util.Stack;

public class InBuiltStackExample {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(21);
        stack.push(63);
        stack.push(801);
        stack.push(-12);
        stack.push(8);

        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }

//        stack.pop(); gives EmptyStackException

        for (int i = 0; i < 10; i++) {
            stack.push(i);
        }
        System.out.println("TOS: " + stack.peek());

    }
}
