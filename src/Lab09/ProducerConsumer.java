package Lab09;

import java.util.concurrent.atomic.AtomicInteger;

public class ProducerConsumer {
    private static final RingBuffer firstBuffer = new RingBuffer(10);
    private static final RingBuffer secondBuffer = new RingBuffer(10);
    private static final AtomicInteger messageNumber = new AtomicInteger();

    public static void main(String[] args) throws InterruptedException {
        for (int i = 1; i <= 5; i++) {
            int producerId = i;
            startDaemon(() -> generateMessages(producerId));
        }

        for (int i = 1; i <= 2; i++) {
            int workerId = i;
            startDaemon(() -> transferMessages(workerId));
        }

        for (int i = 0; i < 100; i++) {
            System.out.println(secondBuffer.take());
        }
    }

    private static void startDaemon(Runnable task) {
        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }

    private static void generateMessages(int producerId) {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                int number = messageNumber.incrementAndGet();
                firstBuffer.put("Потік № " + producerId + " згенерував повідомлення " + number);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void transferMessages(int workerId) {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                String message = firstBuffer.take();
                String number = message.substring(message.lastIndexOf(' ') + 1);
                secondBuffer.put("Потік № " + workerId + " переклав повідомлення " + number);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
