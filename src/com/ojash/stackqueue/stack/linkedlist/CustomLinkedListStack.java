package com.ojash.stackqueue.stack.linkedlist;

import com.ojash.stackqueue.stack.CustomStackException;

public class CustomLinkedListStack {
    private Node top;
    private int size;

    public CustomLinkedListStack() {
        this.top = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.top == null;
    }

    public int size() {
        return this.size;
    }

    public void push(int item) {
        Node node = new Node(item);
        node.next = this.top;
        this.top = node;
        this.size++;
    }

    public int pop() {
        if (this.isEmpty()) {
            throw new CustomStackException("Stack is empty. Cannot pop from an empty stack.");
        }

        int removedItem = this.top.value;
        this.top = this.top.next;
        this.size--;
        return removedItem;
    }

    public int peek() {
        if (this.isEmpty()) {
            throw new CustomStackException("Stack is empty. Cannot peek from an empty stack.");
        }
        return this.top.value;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CustomLinkedListStack{");

        if (this.isEmpty()) {
            stringBuilder.append("[]}");
            return stringBuilder.toString();
        }

        stringBuilder.append("[");

        Node currentNode = this.top;
        while (currentNode != null) {
            int value = currentNode.value;
            stringBuilder.append(value).append(", ");
            currentNode = currentNode.next;
        }

        stringBuilder.setLength(stringBuilder.length() - 2);
        stringBuilder.append("]}");

        return stringBuilder.toString();
    }

    /**
     * Represents a node in the linked list implementation of the stack.
     * Each node contains an integer value and a reference to the next node.
     */
    private static class Node {
        /**
         * The integer value stored in this node.
         */
        private int value;


        /**
         * Reference to the next node in the linked list.
         */
        private Node next;

        /**
         * Default constructor that creates a node with default values.
         */
        public Node() {
        }

        /**
         * Constructs a node with the specified value.
         *
         * @param value the integer value to store in this node
         */
        public Node(int value) {
            this.value = value;
            this.next = null;
        }

        /**
         * Constructs a node with the specified value and next node reference.
         *
         * @param value the integer value to store in this node
         * @param next  the reference to the next node in the linked list
         */
        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }
}
