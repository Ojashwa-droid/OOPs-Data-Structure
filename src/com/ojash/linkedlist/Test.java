package com.ojash.linkedlist;

public class Test {
    public static void main(String[] args) {
        CustomLinkedList linkedList = new CustomLinkedList();

        linkedList.insertFirst(2);
        linkedList.insertFirst(20);
        linkedList.insertFirst(13);

        linkedList.insertLast(24);
        linkedList.insertLast(67);
        linkedList.insertLast(900);

        linkedList.display();

        linkedList.insertAtIndex(100, 3);
        linkedList.insertAtIndex(300, 0);

        linkedList.display();

        String deleted = linkedList.deleteFirst();
        System.out.println(deleted);
        linkedList.display();

        String deletedLast = linkedList.deleteLast();
        System.out.println(deletedLast);
        linkedList.display();

        System.out.println("Deleting at index");

        String delete = linkedList.delete(3);
        System.out.println(delete);
        linkedList.display();

    }
}
