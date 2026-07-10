package com.ojash.linkedlist;

public class CustomCircularLinkedList {

    private Node head;
    private Node tail;
    private int size;

    public CustomCircularLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void insert(int value) {
        Node node = new Node(value);

        if (head == null) {
            head = node;
            tail = node;
            return;
        }

        tail.next = node;
        node.next = head;
        tail = node;
    }

    public void delete(int value) {
        Node current = head;
        Node prev = null;

        // Case 1: List is empty
        if (current == null) return;

        // Case 2: List has only one node, and it's the target
        if (head == tail && head.value == value) {
            head = null;
            tail = null;
            return;
        }

        // Case 3: Target is the head node (and list has > 1 node)
        if (current.value == value) {
            head = head.next;
            tail.next = head;
            return;
        }

        // Case 4: Target is in the middle or at the tail
        prev = current;
        current = current.next;

        while (current != head) {
            if (current.value == value) {
                prev.next = current.next;

                if (current == tail) {
                    tail = prev;
                }
                break;
            }

            prev = current;
            current = current.next;
        }
    }

    public void display() {
        Node node = head;

        if (head == null) {
            System.out.println("Nothing to display. Size is " + this.size);
        }

        do {
            System.out.print(node.value + " -> ");
            node = node.next;
        } while (node != head);

        System.out.print("HEAD");

    }

    private class Node {
        private int value;
        private Node next;

        public Node() {
        }

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }
}
