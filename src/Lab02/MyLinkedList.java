package Lab02;

import java.util.Objects;

public class MyLinkedList implements MyList {
    private static class Node {
        Object value;
        Node next;

        Node(Object value) {
            this.value = value;
        }
    }

    private final Node head = new Node(null);
    private Node tail = head;
    private int size;

    private Node before(int index) {
        Objects.checkIndex(index, size + 1);
        if (index == size) {
            return tail;
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    private Node insertAfter(Node previous, Object element) {
        Node node = new Node(element);
        node.next = previous.next;
        previous.next = node;
        if (previous == tail) {
            tail = node;
        }
        size++;
        return node;
    }

    @Override
    public void add(Object element) {
        insertAfter(tail, element);
    }

    @Override
    public void add(int index, Object element) {
        insertAfter(before(index), element);
    }

    @Override
    public void addAll(Object[] elements) {
        addAll(size, elements);
    }

    @Override
    public void addAll(int index, Object[] elements) {
        Node previous = before(index);
        for (Object element : elements) {
            previous = insertAfter(previous, element);
        }
    }

    @Override
    public Object get(int index) {
        Objects.checkIndex(index, size);
        return before(index).next.value;
    }

    @Override
    public Object remove(int index) {
        Objects.checkIndex(index, size);
        Node previous = before(index);
        Node removed = previous.next;
        previous.next = removed.next;
        if (removed == tail) {
            tail = previous;
        }
        size--;
        return removed.value;
    }

    @Override
    public void set(int index, Object element) {
        Objects.checkIndex(index, size);
        before(index).next.value = element;
    }

    @Override
    public int indexOf(Object element) {
        Node current = head.next;
        int index = 0;
        while (current != null) {
            if (Objects.equals(current.value, element)) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        Node current = head.next;
        for (int i = 0; i < size; i++) {
            result[i] = current.value;
            current = current.next;
        }
        return result;
    }
}
