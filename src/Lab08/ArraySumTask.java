package Lab08;

import java.util.Random;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ArraySumTask extends RecursiveTask<Integer> {
    private final int[] numbers;
    private final int start;
    private final int end;

    public ArraySumTask(int[] numbers, int start, int end) {
        this.numbers = numbers;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        if (end - start < 20) {
            int sum = 0;
            for (int i = start; i < end; i++) {
                sum += numbers[i];
            }
            return sum;
        }

        int middle = start + (end - start) / 2;
        ArraySumTask left = new ArraySumTask(numbers, start, middle);
        ArraySumTask right = new ArraySumTask(numbers, middle, end);

        left.fork();
        int rightSum = right.compute();
        int leftSum = left.join();
        return leftSum + rightSum;
    }

    public static void main(String[] args) {
        int[] numbers = new int[1_000_000];
        Random random = new Random(42);
        int expectedSum = 0;
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(101);
            expectedSum += numbers[i];
        }

        ArraySumTask task = new ArraySumTask(numbers, 0, numbers.length);
        int sum = ForkJoinPool.commonPool().invoke(task);
        System.out.println("ForkJoin sum: " + sum);
        System.out.println("Sequential sum: " + expectedSum);
    }
}
