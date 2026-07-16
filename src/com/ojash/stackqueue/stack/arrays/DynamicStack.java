package com.ojash.stackqueue.stack.arrays;

import com.ojash.stackqueue.stack.CustomStackException;

import java.util.Arrays;

public class DynamicStack extends CustomStack {
    private static final int GROWTH_FACTOR = 2;


    public DynamicStack() {
        super();
    }

    public DynamicStack(int capacity) {
        super(capacity);
    }

    @Override
    public boolean push(int item) throws CustomStackException {
        if (this.isFull()) {
            this.resize();
        }
        return super.push(item);
    }

    private void resize() {
        int[] tempArray = Arrays.copyOf(this.array, this.capacity * GROWTH_FACTOR);
        this.array = tempArray;
        this.capacity *= GROWTH_FACTOR;
    }
}
