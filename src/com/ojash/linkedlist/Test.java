package com.ojash.linkedlist;

public class Test {
    public static void main(String[] args) {


        StringBuilder sb = new StringBuilder();
        sb.append("Hello World");
        sb.deleteCharAt(sb.length() - 1);
        sb.charAt(Math.toIntExact((long) 8));
        sb.append(sb);
        System.out.println(sb.toString());


//        CustomCircularLinkedList list = new CustomCircularLinkedList();
//        list.insert(1);
//        list.insert(12);
//        list.insert(34);
//        list.insert(67);
//
//        list.display();
//        list.delete(34);
//        System.out.println();
//        list.display();



/*        CustomDoublyLinkedList doublyLinkedList = new CustomDoublyLinkedList();
        doublyLinkedList.insertFirst(1);
        doublyLinkedList.insertFirst(34);
        doublyLinkedList.insertFirst(24);
        doublyLinkedList.insertFirst(7);
        doublyLinkedList.insertFirst(9);

        doublyLinkedList.insertLast(24);

        doublyLinkedList.insertAfterNode(9, 37);

        doublyLinkedList.display();*/


/*        CustomLinkedList linkedList = new CustomLinkedList();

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
        linkedList.display();*/



    }
}
