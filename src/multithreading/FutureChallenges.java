package multithreading;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.List;
import java.util.Map;

public final class FutureChallenges {
    private FutureChallenges() {
    }

    public static int futureSimple() throws Exception {
        // Simple challenge
        // Submit a Callable that totals the basket. Retrieve the total using Future.get with a
        // timeout. Expect 60.
        // Syntax: executor.submit(callable); future.get(timeout, unit); future.cancel(true); future.isCancelled()
        List<Integer> basket = List.of(12, 18, 30);

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean futureMedium() throws Exception {
        // Medium challenge
        // Submit a task held by releaseTask. After the task starts, demonstrate that timed get
        // throws TimeoutException. Cancel it and return whether isCancelled reports true.
        // Release the latch during cleanup.
        // Syntax: executor.submit(callable); future.get(timeout, unit); future.cancel(true); future.isCancelled()
        CountDownLatch started = new CountDownLatch(1);
        CountDownLatch releaseTask = new CountDownLatch(1);
        long timeoutMillis = 100;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Map<String, String> futureAdvanced() throws Exception {
        // Advanced challenge
        // Submit both jobs and retrieve their futures independently. Record ok as 42 and bad as
        // invalid input by inspecting the ExecutionException cause. Bound the waits.
        // Syntax: executor.submit(callable); future.get(timeout, unit); future.cancel(true); future.isCancelled()
        Map<String, Callable<Integer>> jobs = Map.of(
                "ok", () -> 42,
                "bad", () -> { throw new IllegalArgumentException("invalid input"); });

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
