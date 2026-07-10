package com.ojash.linkedlist;

public class CustomDoublyLinkedList {

    Node head;
    int size;

    public CustomDoublyLinkedList() {
        this.size = 0;
    }

    public void insertFirst(int value) {
        Node node = new Node(value);

        node.next = head;
        node.prev = null;

        if (head != null) {
            head.prev = node;
        }

        head = node;
        size++;
    }

    public void insertLast(int value) {
        Node node = new Node(value);

        if (head == null) {
            node.prev = null;
            node.next = null;
            head = node;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = node;
        node.prev = temp;
        node.next = null;
        size++;
    }

    public void insertAfterNode(int nodeValue, int value) {
        Node prevNode = find(nodeValue);

        if (prevNode == null) {
            throw new IllegalArgumentException("Node not found");
        }

        Node node = new Node(value);
        node.next = prevNode.next;
        node.prev = prevNode;

        if (prevNode.next != null) {
            prevNode.next.prev = node;
        }

        prevNode.next = node;
        size++;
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

    public void display() {
        System.out.print("Null <-> ");

        Node node = head;
        Node last = null;
        while (node != null) {
            int value = node.value;
            System.out.print(value + " <-> ");
            last = node;
            node = node.next;
        }
        System.out.print("NULL");

        System.out.println();
        System.out.println("Printed in reverse");

        displayReverse(last);
    }

    public void displayReverse(Node last) {
        System.out.print("NULL <->");

        while (last != null) {
            int value = last.value;
            System.out.print(value + " <-> ");
            last = last.prev;
        }
        System.out.print("NULL");

    }

    private class Node {
        private int value;
        private Node next;
        private Node prev;

        public Node() {
        }

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node prev, Node next) {
            this.value = value;
            this.prev = prev;
            this.next = next;
        }
    }
}
