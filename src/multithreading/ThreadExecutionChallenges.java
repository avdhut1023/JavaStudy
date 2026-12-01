package multithreading;

import java.util.concurrent.CountDownLatch;
import java.util.List;

public final class ThreadExecutionChallenges {
    private ThreadExecutionChallenges() {
    }

    public static int threadExecutionSimple() throws Exception {
        // Simple challenge
        // Sum the inputs on a worker and read the result only after join. Return 15.
        // Syntax: thread.start(); thread.join(); Thread.currentThread().isInterrupted(); thread.interrupt()
        List<Integer> inputs = List.of(3, 5, 7);

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> threadExecutionMedium() throws Exception {
        // Medium challenge
        // Run each step on a separate thread in the supplied order by joining each worker before
        // starting the next. Return the recorded order.
        // Syntax: thread.start(); thread.join(); Thread.currentThread().isInterrupted(); thread.interrupt()
        List<String> steps = List.of("load", "validate", "save");

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean threadExecutionAdvanced() throws Exception {
        // Advanced challenge
        // Have a worker announce that it started and then block on finish. Interrupt it from the
        // caller after started opens. Join the worker and return whether it observed
        // InterruptedException. Use bounded waits and release finish during cleanup.
        // Syntax: thread.start(); thread.join(); Thread.currentThread().isInterrupted(); thread.interrupt()
        CountDownLatch started = new CountDownLatch(1);
        CountDownLatch finish = new CountDownLatch(1);

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
