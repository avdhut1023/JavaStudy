package multithreading;

import java.util.List;
import java.util.Map;

public final class CompletableFutureCompositionChallenges {
    private CompletableFutureCompositionChallenges() {
    }

    public static int completableFutureCompositionSimple() throws Exception {
        // Simple challenge
        // Load subtotal and shipping in independent supplyAsync stages on your executor. Combine
        // them and return 135.
        // Syntax: stage.thenCombine(other, merger); stage.thenCompose(nextStage); CompletableFuture.allOf(stages)
        int subtotal = 120;
        int shipping = 15;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static String completableFutureCompositionMedium() throws Exception {
        // Medium challenge
        // Load the user ID asynchronously, then use thenCompose to perform the dependent
        // preferences lookup on the same executor. Return email.
        // Syntax: stage.thenCombine(other, merger); stage.thenCompose(nextStage); CompletableFuture.allOf(stages)
        String userId = "u7";
        Map<String, String> preferences = Map.of("u7", "email");

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> completableFutureCompositionAdvanced() throws Exception {
        // Advanced challenge
        // Start one supplyAsync stage per quantity, recovering from parse errors on each stage.
        // Await all stages and return [7, 0, 3] in input order.
        // Syntax: stage.thenCombine(other, merger); stage.thenCompose(nextStage); CompletableFuture.allOf(stages)
        List<String> quantities = List.of("7", "bad", "3");
        int fallback = 0;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
