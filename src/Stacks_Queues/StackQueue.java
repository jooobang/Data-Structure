package Stacks_Queues;

public class StackQueue implements Queue {
    private ArrayStack inStack;
    private ArrayStack outStack;

    public StackQueue(int capacity) {
        inStack = new ArrayStack(capacity);
        outStack = new ArrayStack(capacity);
    }
    @Override
    public int size() {
        return inStack.size() + outStack.size();
    }

    @Override
    public boolean isEmpty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }

    @Override
    public char front() {
        if (isEmpty()) {
            throw new RuntimeException("Stacks_Queues.Queue is empty");
        }
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
        return outStack.top();
    }

    @Override
    public void enqueue(char o) {
        inStack.push(o);
    }

    @Override
    public char dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Stacks_Queues.Queue is empty");
        }
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
        return outStack.pop();
    }
}