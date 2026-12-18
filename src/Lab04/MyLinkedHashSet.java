package Lab04;

import java.util.HashMap;

public class MyLinkedHashSet<E> {
    private class Node {
        E value;
        Node previous;
        Node next;

        Node(E value) {
            this.value = value;
        }
    }

    private final HashMap<E, Node> nodes = new HashMap<>();
    private Node first;
    private Node last;

    public boolean add(E value) {
        if (contains(value)) {
            return false;
        }
        Node node = new Node(value);
        nodes.put(value, node);
        node.previous = last;
        if (last == null) {
            first = node;
        } else {
            last.next = node;
        }
        last = node;
        return true;
    }

    public boolean remove(E value) {
        Node node = nodes.remove(value);
        if (node == null) {
            return false;
        }
        if (node.previous == null) {
            first = node.next;
        } else {
            node.previous.next = node.next;
        }
        if (node.next == null) {
            last = node.previous;
        } else {
            node.next.previous = node.previous;
        }
        return true;
    }

    public boolean contains(E value) {
        return nodes.containsKey(value);
    }

    public int size() {
        return nodes.size();
    }

    public Object[] toArray() {
        Object[] result = new Object[size()];
        Node current = first;
        for (int i = 0; i < result.length; i++) {
            result[i] = current.value;
            current = current.next;
        }
        return result;
    }
}
