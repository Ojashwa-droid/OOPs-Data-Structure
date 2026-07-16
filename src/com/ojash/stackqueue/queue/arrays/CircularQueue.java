package com.ojash.stackqueue.queue.arrays;

import com.ojash.stackqueue.queue.CustomQueueException;

public sealed class CircularQueue permits DynamicQueue{
    protected int[] array;
    private static final int DEFAULT_CAPACITY = 10;
    protected int capacity;
    protected int size;
    protected int front;
    protected int rear;

    public CircularQueue() {
        this(DEFAULT_CAPACITY);
    }

    public CircularQueue(int capacity) {
        this.array = new int[capacity];
        this.capacity = capacity;
        this.rear = 0;
        this.front = 0;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    protected boolean isFull() {
        return this.size == capacity;
    }

    public int size() {
        return this.size;
    }

    public boolean insert(int item) {
        if (this.isFull()) {
            throw new CustomQueueException("Circular Queue is full");
        }
        this.array[this.rear] = item;
        this.rear = (this.rear + 1) % this.capacity;
        this.size++;
        return true;
    }

    public int remove() {
        if (this.isEmpty()) {
            throw new CustomQueueException("Circular Queue is empty. Cannot remove from an empty queue.");
        }
        int removedItem = this.array[this.front];
        this.front = (this.front + 1) % this.capacity;
        this.size--;
        return removedItem;
    }

    public int peek() {
        if (this.isEmpty()) {
            throw new CustomQueueException("Circular Queue is empty. Cannot peek from an empty queue.");
        }
        return this.array[this.front];
    }

    public void displayQueue(){
        if(this.isEmpty()){
            throw new CustomQueueException("Circular Queue is empty. Cannot display an empty queue.");
        }
        // method 1
//        int count = this.size;
//        int index = this.front;

//        while (count > 0) {
//            System.out.print(this.array[index] + " ");
//            index = (index + 1) % this.capacity;
//            count--;
//        }

        // method 2
        int index = this.front;
        do {
            System.out.print(this.array[index] + " ");
            index = (index + 1) % this.capacity;
        } while (index != this.rear);


        System.out.println();
    }

}
