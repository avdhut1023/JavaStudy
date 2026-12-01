package multithreading;

import java.util.List;

public final class SupplyAsyncChallenges {
    private SupplyAsyncChallenges() {
    }

    public static int supplyAsyncSimple() throws Exception {
        // Simple challenge
        // Use supplyAsync with a dedicated executor to calculate the total. Return 50.
        // Syntax: CompletableFuture.supplyAsync(supplier, executor); stage.thenApply(mapper); stage.exceptionally(fallback)
        List<Integer> prices = List.of(10, 15, 25);

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static String supplyAsyncMedium() throws Exception {
        // Medium challenge
        // Use supplyAsync to calculate a subtotal and thenApply to format it as USD 150.
        // Syntax: CompletableFuture.supplyAsync(supplier, executor); stage.thenApply(mapper); stage.exceptionally(fallback)
        List<Integer> prices = List.of(25, 50, 75);

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static int supplyAsyncAdvanced() throws Exception {
        // Advanced challenge
        // Parse quantity with supplyAsync. Recover from NumberFormatException using
        // exceptionally and return the fallback. Propagate unrelated failures.
        // Syntax: CompletableFuture.supplyAsync(supplier, executor); stage.thenApply(mapper); stage.exceptionally(fallback)
        String quantity = "unavailable";
        int fallbackQuantity = 0;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
