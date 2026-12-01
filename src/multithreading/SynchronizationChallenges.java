package multithreading;

import java.util.List;
import java.util.Map;

public final class SynchronizationChallenges {
    private SynchronizationChallenges() {
    }

    public static int synchronizationSimple() throws Exception {
        // Simple challenge
        // Use a synchronized block around each increment of a shared counter. Join all workers
        // and return 4000.
        // Syntax: synchronized (monitor) { ... }; synchronized instanceMethod()
        int workers = 4;
        int incrementsPerWorker = 1_000;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static int synchronizationMedium() throws Exception {
        // Medium challenge
        // Use a synchronized instance method for each check-and-decrement reservation. Return
        // the remaining stock. Assert it never goes negative. The exact remainder may depend on
        // task order.
        // Syntax: synchronized (monitor) { ... }; synchronized instanceMethod()
        int initialStock = 10;
        List<Integer> requests = List.of(4, 3, 5, 2);

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Map<String, Integer> synchronizationAdvanced() throws Exception {
        // Advanced challenge
        // Run two workers transferring one unit in opposite directions. Protect each complete
        // transfer with the same monitor. Join both workers and return A=100, B=100.
        // Syntax: synchronized (monitor) { ... }; synchronized instanceMethod()
        Map<String, Integer> initialBalances = Map.of("A", 100, "B", 100);
        int transfersPerWorker = 20;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
