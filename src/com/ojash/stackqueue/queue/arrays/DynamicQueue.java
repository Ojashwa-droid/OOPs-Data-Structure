package com.ojash.stackqueue.queue.arrays;

public non-sealed class DynamicQueue extends CircularQueue {
    private final static int GROWTH_FACTOR = 2;

    public DynamicQueue() {
        super();
    }

    public DynamicQueue(int capacity) {
        super(capacity);
    }

    private void grow() {
        int[] tempArray = new int[this.capacity * GROWTH_FACTOR];

        for (int i = 0; i < this.size; i++) {
            tempArray[i] = this.array[(this.front + i) % this.capacity];
        }

        this.array = tempArray;
        this.front = 0;
        this.rear = this.size;
        this.capacity *= GROWTH_FACTOR;
    }

    @Override
    public boolean insert(int item) {
        if (this.isFull()) {
            this.grow();
        }
        return super.insert(item);
    }
}
