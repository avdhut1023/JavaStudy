package multithreading;

import java.util.List;

public final class ThreadCreationChallenges {
    private ThreadCreationChallenges() {
    }

    public static String threadCreationSimple() throws Exception {
        // Simple challenge
        // Create a platform thread from a Runnable. Start it, join it, and return the name
        // observed by the Runnable.
        // Syntax: new Thread(runnable, name); class Worker extends Thread { public void run() { ... } }; Thread.ofVirtual().name(name).unstarted(runnable)
        String workerName = "inventory-worker";

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> threadCreationMedium() throws Exception {
        // Medium challenge
        // Define a local Thread subclass that squares its assigned input. Start all workers,
        // join all of them, and return [4, 16, 36] in input order.
        // Syntax: new Thread(runnable, name); class Worker extends Thread { public void run() { ... } }; Thread.ofVirtual().name(name).unstarted(runnable)
        List<Integer> inputs = List.of(2, 4, 6);

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean threadCreationAdvanced() throws Exception {
        // Advanced challenge
        // Build an unstarted named virtual thread. Check it starts in NEW, then start and join
        // it. Return whether the task itself observed that it ran on a virtual thread with the
        // given name.
        // Syntax: new Thread(runnable, name); class Worker extends Thread { public void run() { ... } }; Thread.ofVirtual().name(name).unstarted(runnable)
        String workerName = "receipt-worker";

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
