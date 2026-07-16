package com.ojash.stackqueue.queue.linkedlist;


import com.ojash.stackqueue.queue.CustomQueueException;

/**
 * A custom queue implementation using a linked list data structure.
 * This queue follows the FIFO (First-In-First-Out) principle and supports
 * standard queue operations like insert, remove, and peek.
 */
public class CustomLinkedListQueue<T> {
    private Node<T> front;
    private Node<T> rear;
    private int size;

    /**
     * Constructs an empty queue with front and rear references set to null.
     */
    public CustomLinkedListQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    /**
     * Checks if the queue is empty.
     *
     * @return true if the queue contains no elements, false otherwise
     */
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Returns the number of elements in the queue.
     *
     * @return the current size of the queue
     */
    public int size() {
        return this.size;
    }

    /**
     * Inserts an element at the rear of the queue.
     *
     * @param item the integer value to be added to the queue
     */
    public void insert(T item) {
        if (this.isEmpty()) {
            Node<T> node = new Node<>(item);
            this.front = node;
            this.rear = node;
            this.size++;
            return;
        }

        Node<T> node = new Node<>(item);
        this.rear.next = node;
        this.rear = node;
        this.size++;
    }

    /**
     * Removes and returns the element at the front of the queue.
     *
     * @return the removed element from the front of the queue
     * @throws CustomQueueException if the queue is empty
     */
    public T remove() {
        if (this.isEmpty()) {
            throw new CustomQueueException("Queue is empty. Cannot remove element from an empty queue.");
        }

        T removedItem = this.front.value;
        this.front = this.front.next;
        if (this.front == null) {
            this.rear = null;
        }
        this.size--;
        return removedItem;
    }

    /**
     * Returns the element at the front of the queue without removing it.
     *
     * @return the element at the front of the queue
     * @throws CustomQueueException if the queue is empty
     */
    public T peek() {
        if (this.isEmpty()) {
            throw new CustomQueueException("Queue is empty. Cannot peek element from an empty queue.");
        }
        return this.front.value;
    }

    /**
     * Returns a string representation of the queue.
     *
     * @return a string representation showing all elements in the queue
     */
    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CustomLinkedListQueue{");

        if (this.isEmpty()) {
            stringBuilder.append("[]}");
            return stringBuilder.toString();
        }

        stringBuilder.append("[");

        Node<T> currentNode = this.front;
        while (currentNode != null) {
            stringBuilder.append(currentNode.value).append(", ");
            currentNode = currentNode.next;
        }

        stringBuilder.delete(stringBuilder.length() - 2, stringBuilder.length());
        stringBuilder.append("]}");
        return stringBuilder.toString();
    }

    /**
     * Represents a node in the linked list implementation of the queue.
     * Each node contains an integer value and a reference to the next node.
     */
    private static class Node<T> {
        /**
         * The integer value stored in this node.
         */
        private T value;


        /**
         * Reference to the next node in the linked list.
         */
        private Node<T> next;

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
        public Node(T value) {
            this.value = value;
            this.next = null;
        }

        /**
         * Constructs a node with the specified value and next node reference.
         *
         * @param value the integer value to store in this node
         * @param next  the reference to the next node in the linked list
         */
        public Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }
}
