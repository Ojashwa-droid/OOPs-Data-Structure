package com.ojash.stackqueue.queue.arrays;

public class Test {
    public static void main(String[] args) {
/*        CustomQueue queue = new CustomQueue();
        queue.insert(1);
        queue.insert(2);
        queue.insert(3);

        System.out.println(queue);
        System.out.println("First element of the queue: " + queue.peek());
        System.out.println(queue.remove());
        System.out.println(queue);
*/

        CircularQueue queue = new CircularQueue(5);
        queue.insert(1);
        queue.insert(2);
        queue.insert(3);
        queue.insert(4);
        queue.insert(5);

        queue.displayQueue();
        System.out.println("Removed item: "+ queue.remove());
        queue.displayQueue();

        queue.insert(234);
        queue.displayQueue();
    }
}
