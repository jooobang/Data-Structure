package Lists_Iterators;

public class MyArrayList {
    private Object[] data;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    public MyArrayList() {
        data = new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    //size
    public int size() {
        return size;
    }

    //isEmpty
    public boolean isEmpty() {
        return size == 0;
    }

    //Index 반환 (Exception 처리용)
    private void checkIndex(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index: " + i);
        }
    }

    //내부 배열 크기 확장
    private void ensureCapacity() {
        if (size == data.length) {
            Object[] newData = new Object[data.length * 2];
            System.arraycopy(data, 0, newData, 0, size);
            data = newData;
        }
    }

    //get
    public Object get(int i) {
        checkIndex(i);
        return data[i];
    }

    //set
    public Object set(int i, Object e) {
        checkIndex(i);
        Object old = data[i];
        data[i] = e;
        return old;
    }

    //add
    public void add(int i, Object e) {
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException("Index: " + i);
        }
        ensureCapacity();
        for (int j = size - 1; j >= i; j--) {
            data[j + 1] = data[j];
        }
        data[i] = e;
        size++;
    }

    //remove
    public Object remove(int i) {
        checkIndex(i);
        Object old = data[i];
        for (int j = i; j < size - 1; j++) {
            data[j] = data[j + 1];
        }
        data[size - 1] = null; // 메모리 누수 방지
        size--;
        return old;
    }
}