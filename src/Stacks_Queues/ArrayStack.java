package Stacks_Queues;

public class ArrayStack implements Stack {
    private char[] data;   // 스택 저장 배열
    private int top;       // 현재 스택의 맨 위 인덱스

    public ArrayStack(int capacity) {
        data = new char[capacity];
        top = -1; // 처음에는 비어있으므로 -1
    }

    @Override
    public int size() {
        return top + 1;
    }

    @Override
    public boolean isEmpty() {
        return top == -1;
    }

    @Override
    public char top() {
        if (isEmpty()) {
            throw new RuntimeException("Stacks_Queues.Stack is empty");
        }
        return data[top];
    }

    @Override
    public char push(char o) {
        if (top == data.length - 1) {
            throw new RuntimeException("Stacks_Queues.Stack Overflow");
        }
        data[++top] = o;
        return o;
    }

    @Override
    public char pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stacks_Queues.Stack Underflow");
        }
        return data[top--];
    }
}
