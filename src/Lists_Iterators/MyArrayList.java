package Lists_Iterators;

public class MyArrayList {
    private Object[] data;   // 내부 배열
    private int size;        // 현재 저장된 원소 개수
    private static final int DEFAULT_CAPACITY = 10;

    // 생성자
    public MyArrayList() {
        data = new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    // 크기 반환
    public int size() {
        return size;
    }

    // 비어있는지 확인
    public boolean isEmpty() {
        return size == 0;
    }

    // 인덱스 체크 (예외 처리용)
    private void checkIndex(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index: " + i);
        }
    }

    // 내부 배열 크기 확장
    private void ensureCapacity() {
        if (size == data.length) {
            Object[] newData = new Object[data.length * 2];
            System.arraycopy(data, 0, newData, 0, size);
            data = newData;
        }
    }

    // get
    public Object get(int i) {
        checkIndex(i);
        return data[i];
    }

    // set
    public Object set(int i, Object e) {
        checkIndex(i);
        Object old = data[i];
        data[i] = e;
        return old;
    }

    // add (삽입)
    public void add(int i, Object e) {
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException("Index: " + i);
        }
        ensureCapacity();
        // 뒤로 밀기
        for (int j = size - 1; j >= i; j--) {
            data[j + 1] = data[j];
        }
        data[i] = e;
        size++;
    }

    // remove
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

    // 디버깅용 출력
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(data[i]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}