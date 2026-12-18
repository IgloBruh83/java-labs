package Lab04;

import java.util.Arrays;
import java.util.Objects;
import java.util.RandomAccess;

public class MyArrayList<E> implements MyList<E>, RandomAccess {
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
    public void add(E element) {
        add(size, element);
    }

    @Override
    public void add(int index, E element) {
        makeSpace(index, 1);
        data[index] = element;
    }

    @Override
    public void addAll(E[] elements) {
        addAll(size, elements);
    }

    @Override
    public void addAll(int index, E[] elements) {
        makeSpace(index, elements.length);
        System.arraycopy(elements, 0, data, index, elements.length);
    }

    @Override
    @SuppressWarnings("unchecked")
    public E get(int index) {
        Objects.checkIndex(index, size);
        return (E) data[index];
    }

    @Override
    public E remove(int index) {
        E removed = get(index);
        size--;
        System.arraycopy(data, index + 1, data, index, size - index);
        data[size] = null;
        return removed;
    }

    @Override
    public void set(int index, E element) {
        Objects.checkIndex(index, size);
        data[index] = element;
    }

    @Override
    public int indexOf(E element) {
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
