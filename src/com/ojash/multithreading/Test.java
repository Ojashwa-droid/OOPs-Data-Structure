package com.ojash.multithreading;

public class Test {
    public static void main(String[] args) {
        World world = new World();
        Thread thread = new Thread(world);
        thread.start();

        for (; ; ) {
            System.out.println("Thread name: " + Thread.currentThread().getName());
        }
    }
}
