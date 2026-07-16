package com.ojash.stackqueue.stack.arrays;

import com.ojash.stackqueue.stack.CustomStackException;

import java.util.Arrays;
import java.util.Objects;

public class CustomStack {
    protected int[] array;
    private static final int DEFAULT_CAPACITY = 10;
    protected int capacity;
    protected int top;

    public CustomStack() {
        this(DEFAULT_CAPACITY);
    }

    public CustomStack(int capacity) {
        this.array = new int[capacity];
        this.capacity = capacity;
        this.top = -1;
    }

    public boolean isEmpty() {
        return this.top == -1;
    }

    protected boolean isFull() {
        return this.top == capacity - 1;
    }

    public int size() {
        return top + 1;
    }

    public boolean push(int item) throws CustomStackException {
        if (this.isFull()) {
            throw new CustomStackException("Stack is full");
        }
        top++;
        array[top] = item;
        return true;
    }

    public int pop() throws CustomStackException {
        if (this.isEmpty()) {
            throw new CustomStackException("Stack is empty. Cannot pop from an empty stack");
        }

        return array[top--];
    }

    public int peek() throws CustomStackException {
        if (this.isEmpty()) {
            throw new CustomStackException("Stack is empty. Cannot pop from an empty stack");
        }
        return array[top];
    }

    @Override
    public String toString() {
        return "CustomStack{" +
                "array=" + Arrays.toString(array) +
                '}';
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CustomStack that = (CustomStack) o;
        return capacity == that.capacity && top == that.top && Objects.deepEquals(array, that.array);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(array), capacity, top);
    }
}
