package multithreading;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public final class ForkJoinExample {
    private ForkJoinExample() {
    }

    public static void main(String[] args) {
        int[] readings = {1, 2, 3, 4, 5, 6, 7, 8};
        int threshold = 2;

        // The caller submits the root task and waits for its completed result.
        // The dedicated pool owns the worker threads and closes after the work.
        try (ForkJoinPool pool = new ForkJoinPool(2)) {
            int result = pool.invoke(new SumTask(readings, 0, readings.length, threshold));
            System.out.println("Total = " + result); // 36
        }
    }

    private static final class SumTask extends RecursiveTask<Integer> {
        private static final long serialVersionUID = 1L;

        private final int[] readings;
        private final int from;
        private final int to;
        private final int threshold;

        private SumTask(int[] readings, int from, int to, int threshold) {
            this.readings = readings;
            this.from = from;
            this.to = to;
            this.threshold = threshold;
        }

        @Override
        protected Integer compute() {
            // Each leaf sums its half-open range [from, to) directly.
            if (to - from <= threshold) {
                int sum = 0;
                for (int index = from; index < to; index++) {
                    sum += readings[index];
                }
                System.out.printf("%s computed [%d, %d) = %d%n",
                        Thread.currentThread().getName(), from, to, sum);
                return sum;
            }

            // The root splits [0, 8) into [0, 4) and [4, 8).
            // Each of those splits once more, producing four two-element leaves.
            int middle = from + (to - from) / 2;
            SumTask left = new SumTask(readings, from, middle, threshold);
            SumTask right = new SumTask(readings, middle, to, threshold);

            // fork makes the left task available for a pool worker to steal.
            // This worker computes the right task while the left is available.
            left.fork();
            int rightSum = right.compute();
            int leftSum = left.join();

            // join supplies the completed left result. Each task returns its
            // own subtotal, and both tasks only read the shared array.
            return leftSum + rightSum;
        }
    }
}
