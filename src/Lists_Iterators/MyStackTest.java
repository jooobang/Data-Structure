package Lists_Iterators;

import java.util.EmptyStackException;

public class MyStackTest {
    public static void main(String[] args) {
        MyStack stack = new MyStack();

        System.out.println("--- 1 to 10 push ---");
        for (int i = 1; i <= 10; i++) {
            stack.push(i);
        }
        System.out.println("Current size: " + stack.size());

        System.out.println("\n--- pop until empty ---");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
        System.out.println("Final size: " + stack.size());

        //Pop Exception 처리
        System.out.println("\n--- Exception Test ---");
        try {
            stack.pop();
        } catch (EmptyStackException e) {
            System.out.println("Success: Caught exception for pop on empty stack.");
        }
    }
}