package Lists_Iterators;

import java.util.EmptyStackException;

public class MyStack {
    private final MyArrayList list;
    public MyStack() {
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
    public void push(Object element) {
        list.add(size(), element);
    }
    public Object pop() {
        if (isEmpty()){
            throw new EmptyStackException();
        }
        return list.remove(size()-1);
    }
    public Object top(){
        if (isEmpty()){
            throw new EmptyStackException();
        }
        return list.get(size()-1);
    }
}