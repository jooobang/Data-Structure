package Lists_Iterators;

import java.util.NoSuchElementException;

public class MyQueueTest {
    public static void main(String[] args) {
        MyQueue queue = new MyQueue();

        System.out.println("--- 1 to 10 enqueue ---");
        for (int i = 1; i <= 10; i++) {
            queue.enqueue(i);
        }
        System.out.println("Current size: " + queue.size());

        System.out.println("\n--- dequeue until empty ---");
        while (!queue.isEmpty()) {
            System.out.println(queue.dequeue());
        }
        System.out.println("Final size: " + queue.size());

        // Dequeue Exception 처리
        System.out.println("\n--- Exception Test ---");
        try {
            queue.dequeue();
        } catch (NoSuchElementException e) {
            System.out.println("Success: Caught exception for dequeue on empty queue.");
        }
    }
}