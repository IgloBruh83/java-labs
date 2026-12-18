package Lab09;

public class RingBuffer {
    private static class Node {
        String message;
        Node next;
    }

    private Node head;
    private Node tail;

    public RingBuffer(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Місткість має бути додатною");
        }

        head = new Node();
        Node last = head;
        for (int i = 0; i < capacity; i++) {
            last.next = new Node();
            last = last.next;
        }
        last.next = head;
        tail = head;
    }

    public synchronized void put(String message) throws InterruptedException {
        while (tail.next == head) {
            wait();
        }

        tail.message = message;
        tail = tail.next;
        notifyAll();
    }

    public synchronized String take() throws InterruptedException {
        while (head == tail) {
            wait();
        }

        String message = head.message;
        head.message = null;
        head = head.next;
        notifyAll();
        return message;
    }
}
