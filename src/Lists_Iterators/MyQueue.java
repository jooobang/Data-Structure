package Lists_Iterators;

import java.util.NoSuchElementException;

public class MyQueue {
    private final MyArrayList list;
    public MyQueue() {
        list = new MyArrayList();
    }

    //Public Method
    public int size(){
        return list.size();
    }
    public boolean isEmpty(){
        return list.isEmpty();
    }

    //Main Function Method
    public void enqueue(Object element){
        list.add(size(), element);
    }
    public Object dequeue(){
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return list.remove(0);
    }
    public Object front(){
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return list.get(0);
    }
}
