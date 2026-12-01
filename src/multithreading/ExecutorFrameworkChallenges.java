package multithreading;

import java.util.concurrent.Callable;
import java.util.List;

public final class ExecutorFrameworkChallenges {
    private ExecutorFrameworkChallenges() {
    }

    public static List<String> executorFrameworkSimple() throws Exception {
        // Simple challenge
        // Use a single-thread executor and execute to process the orders. Wait for completion
        // and return their IDs in submission order.
        // Syntax: executor.execute(runnable); executor.invokeAll(callables); executor.invokeAny(callables)
        List<String> orders = List.of("A12", "B34", "C56");

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> executorFrameworkMedium() throws Exception {
        // Medium challenge
        // Treat each price as a separate quote. Use invokeAll to calculate extended prices and
        // return [30, 60, 90] in task order.
        // Syntax: executor.execute(runnable); executor.invokeAll(callables); executor.invokeAny(callables)
        List<Integer> itemPrices = List.of(10, 20, 30);
        int quantity = 3;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static String executorFrameworkAdvanced() throws Exception {
        // Advanced challenge
        // Use timed invokeAny to return the first successful carrier. Either standard or express
        // is valid. Close the executor after the call.
        // Syntax: executor.execute(runnable); executor.invokeAll(callables); executor.invokeAny(callables)
        List<Callable<String>> carriers = List.of(
                () -> { throw new IllegalStateException("Carrier offline"); },
                () -> "standard",
                () -> "express");

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
