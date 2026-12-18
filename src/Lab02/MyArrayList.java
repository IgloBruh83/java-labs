package Lab02;

import java.util.Arrays;
import java.util.Objects;
import java.util.RandomAccess;

public class MyArrayList implements MyList, RandomAccess {
    private Object[] data = new Object[8];
    private int size;

    private void makeSpace(int index, int count) {
        Objects.checkIndex(index, size + 1);
        if (size + count > data.length) {
            int capacity = Math.max(data.length * 2, size + count);
            data = Arrays.copyOf(data, capacity);
        }
        System.arraycopy(data, index, data, index + count, size - index);
        size += count;
    }

    @Override
    public void add(Object element) {
        add(size, element);
    }

    @Override
    public void add(int index, Object element) {
        makeSpace(index, 1);
        data[index] = element;
    }

    @Override
    public void addAll(Object[] elements) {
        addAll(size, elements);
    }

    @Override
    public void addAll(int index, Object[] elements) {
        makeSpace(index, elements.length);
        System.arraycopy(elements, 0, data, index, elements.length);
    }

    @Override
    public Object get(int index) {
        Objects.checkIndex(index, size);
        return data[index];
    }

    @Override
    public Object remove(int index) {
        Object removed = get(index);
        size--;
        System.arraycopy(data, index + 1, data, index, size - index);
        data[size] = null;
        return removed;
    }

    @Override
    public void set(int index, Object element) {
        Objects.checkIndex(index, size);
        data[index] = element;
    }

    @Override
    public int indexOf(Object element) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(data[i], element)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Object[] toArray() {
        return Arrays.copyOf(data, size);
    }
}
