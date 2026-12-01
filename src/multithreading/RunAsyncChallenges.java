package multithreading;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.List;
import java.util.Set;

public final class RunAsyncChallenges {
    private RunAsyncChallenges() {
    }

    public static List<String> runAsyncSimple() throws Exception {
        // Simple challenge
        // Use runAsync on a dedicated executor to append the message. Await the
        // CompletableFuture<Void>, then return [invoice-created].
        // Syntax: CompletableFuture.runAsync(action, executor); stage.thenRun(action); CompletableFuture.allOf(stages)
        List<String> events = new ArrayList<>();
        String message = "invoice-created";

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> runAsyncMedium() throws Exception {
        // Medium challenge
        // Run the first action using runAsync and attach the second with thenRun. Wait for the
        // chain and return [reserve, notify].
        // Syntax: CompletableFuture.runAsync(action, executor); stage.thenRun(action); CompletableFuture.allOf(stages)
        String first = "reserve";
        String second = "notify";
        List<String> events = new ArrayList<>();

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Set<String> runAsyncAdvanced() throws Exception {
        // Advanced challenge
        // Launch one runAsync action per order on a custom executor. Use allOf to await them and
        // return all three processed IDs.
        // Syntax: CompletableFuture.runAsync(action, executor); stage.thenRun(action); CompletableFuture.allOf(stages)
        Set<String> processed = ConcurrentHashMap.newKeySet();
        List<String> orderIds = List.of("A12", "B34", "C56");

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
