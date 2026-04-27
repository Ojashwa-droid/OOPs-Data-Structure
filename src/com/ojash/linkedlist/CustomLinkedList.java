package com.ojash.linkedlist;

public class CustomLinkedList {
    private Node head;
    private Node tail;
    private int size;

    public CustomLinkedList() {
        this.size = 0;
    }

    public void insertFirst(int value) {
        Node node = new Node(value);
        node.next = head;
        head = node;

        // If this is the first element, set tail to head
        if (tail == null) {
            tail = head;
        }
        size++;
    }

    public void insertLast(int value) {
        if (tail == null) {
            insertFirst(value);
            return;
        }

        Node node = new Node(value);
        tail.next = node;
        tail = node;
        size++;
    }

    public void insertAtIndex(int value, int index) {
        if (index < 0 || index > size) {
            throw new IllegalArgumentException("Invalid index");
        }

        if (index == 0) {
            insertFirst(value);
            return;
        } else if (index == size) {
            insertLast(value);
            return;
        }

        Node currNode = head;
        for (int i = 0; i < index - 1; i++) {
            currNode = currNode.next;
        }

        Node newNode = new Node(value);
        newNode.next = currNode.next;
        currNode.next = newNode;
        size++;
    }

    public String deleteFirst() {
        if (head == null) {
            return null;
        }

        Node prevFirst = head;
        head = head.next;
        prevFirst.next = null;
        size--;

        if (head == null) {
            tail = null;
        }

        return prevFirst.toString();
    }

    public String deleteLast() {
        if (size <= 1) {
            return deleteFirst();
        }
        Node secondLast = get(size - 2);
        Node lastNode = tail;
        tail = secondLast;
        tail.next = null;
        size--;

        return lastNode.toString();
    }

    public String delete(int index) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("Invalid index");
        }

        if (index == 0) {
            return deleteFirst();
        } else if (index == size - 1) {
            return deleteLast();
        }

        Node prev = get(index - 1);
        Node removedNode = prev.next;
        prev.next = removedNode.next;
        removedNode.next = null;
        size--;

        return removedNode.toString();
    }

    public Node find(int value) {
        Node node = head;

        while (node != null) {
            if (node.value == value) {
                return node;
            }
            node = node.next;
        }
        return null;
    }

    public Node get(int index) {
        Node node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }

    public void display() {
        Node temp = head;

        while (temp != null) {
            int value = temp.value;
            temp = temp.next;
            System.out.print(value + " -> ");
        }

        System.out.println("NULL");
    }


    @Override
    public String toString() {
        return "CustomLinkedList {" +
                "head=" + head +
                ", tail=" + tail +
                ", size=" + size +
                '}';
    }

    // Internal private class representing the node of a linked list.
    private class Node {
        private int value;
        private Node next;

        public Node(int data) {
            this.value = data;
            this.next = null;
        }

        public Node(int data, Node node) {
            this.value = data;
            this.next = node;
        }

        @Override
        public String toString() {
            return "Node{" +
                    "data=" + value +
                    ", next=" + next +
                    '}';
        }
    }
}
