package com.ojash.stackqueue.queue.arrays;

import com.ojash.stackqueue.queue.CustomQueueException;

import java.util.Arrays;

public class CustomQueue {
    private final int[] array;
    private static final int DEFAULT_CAPACITY = 10;
    private final int capacity;
    private int rear;

    public CustomQueue() {
        this(DEFAULT_CAPACITY);
    }

    public CustomQueue(int capacity) {
        this.array = new int[capacity];
        this.capacity = capacity;
        this.rear = 0;
    }

    public boolean isEmpty() {
        return this.rear == 0;
    }

    private boolean isFull() {
        return this.rear == capacity;
    }

    public int size() {
        return this.rear;
    }

    public boolean insert(int item) {
        if (this.isFull()) {
            throw new CustomQueueException("Queue is full");
        }
        this.array[this.rear++] = item;
        return true;
    }

    public int remove() {
        if (this.isEmpty()) {
            throw new CustomQueueException("Queue is empty. Cannot remove from an empty queue.");
        }
        int removedItem = this.array[0];

        // shift the elements to the left
        System.arraycopy(this.array, 1, this.array, 0, this.rear - 1);
        this.rear--;
        return removedItem;
    }

    public int peek() {
        if (this.isEmpty()) {
            throw new CustomQueueException("Queue is empty. Cannot peek from an empty queue.");
        }
        return this.array[0];
    }

    @Override
    public String toString() {
        return "CustomQueue{" +
                "array=" + Arrays.toString(array) +
                '}';
    }
}
