package multithreading;

import java.util.concurrent.CountDownLatch;
import java.util.List;

public final class ThreadPoolChallenges {
    private ThreadPoolChallenges() {
    }

    public static int threadPoolSimple() throws Exception {
        // Simple challenge
        // Use a fixed pool for the jobs. Keep both workers occupied behind a latch until both
        // have started, then let all jobs complete. Return the number of distinct worker thread
        // IDs observed. Expect 2.
        // Syntax: Executors.newFixedThreadPool(size); new ThreadPoolExecutor(core, max, keepAlive, unit, queue, factory, handler)
        int poolSize = 2;
        List<Integer> jobs = List.of(1, 2, 3, 4, 5, 6);

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> threadPoolMedium() throws Exception {
        // Medium challenge
        // Use a named ThreadFactory and a fixed pool. Return one worker name per submitted job
        // in submission order. Every name must start with billing-.
        // Syntax: Executors.newFixedThreadPool(size); new ThreadPoolExecutor(core, max, keepAlive, unit, queue, factory, handler)
        int poolSize = 2;
        String workerPrefix = "billing-";
        List<Integer> jobs = List.of(11, 22, 33, 44);

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean threadPoolAdvanced() throws Exception {
        // Advanced challenge
        // Model a saturated pool using a bounded queue and AbortPolicy. Occupy the worker,
        // enqueue a second job, and verify submission of the third throws
        // RejectedExecutionException. Release the worker before closing the pool.
        // Syntax: Executors.newFixedThreadPool(size); new ThreadPoolExecutor(core, max, keepAlive, unit, queue, factory, handler)
        int poolSize = 1;
        int queueCapacity = 1;
        CountDownLatch releaseWorker = new CountDownLatch(1);

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
