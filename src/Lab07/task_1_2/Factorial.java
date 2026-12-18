package Lab07.task_1_2;

import java.util.stream.LongStream;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class Factorial {

    public static long factorial(long n) {
        if (n < 0) {
            throw new IllegalArgumentException("Факторіал визначено лише для невід’ємних чисел");
        }
        return LongStream.rangeClosed(1, n).reduce(1L, Math::multiplyExact);
    }
}
