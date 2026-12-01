package multithreading;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class CompletableFutureExecutorExample {
    private CompletableFutureExecutorExample() {
    }

    public static void main(String[] args)
            throws InterruptedException, ExecutionException, TimeoutException {
        List<Integer> itemPrices = List.of(20, 35, 45);
        int shippingFee = 15;

        // ThreadFactory gives the dedicated executor's workers recognizable names.
        try (ExecutorService executor = Executors.newFixedThreadPool(
                2, Thread.ofPlatform().name("checkout-", 1).factory())) {

            // These suppliers can run independently. Each future holds a value.
            CompletableFuture<Integer> subtotal = CompletableFuture.supplyAsync(() -> {
                log("Calculating subtotal");
                return itemPrices.stream().mapToInt(Integer::intValue).sum();
            }, executor);

            CompletableFuture<Integer> shipping = CompletableFuture.supplyAsync(() -> {
                log("Looking up shipping");
                return shippingFee;
            }, executor);

            // The combination is scheduled on the same executor after both
            // inputs complete successfully. No worker waits for another future.
            CompletableFuture<Integer> total = subtotal.thenCombineAsync(
                    shipping, Integer::sum, executor);

            // thenCompose schedules the dependent stage once the total exists and
            // flattens the result to a single CompletableFuture<String>.
            CompletableFuture<String> receipt = total.thenCompose(amount ->
                    CompletableFuture.supplyAsync(() -> "Receipt total = USD " + amount, executor));

            // runAsync returns CompletableFuture<Void> because the action only
            // performs a side effect. This independent audit can run at any time.
            CompletableFuture<Void> audit = CompletableFuture.runAsync(
                    () -> log("Checkout received"), executor);

            // thenAcceptAsync runs the receipt action only when its text is ready.
            CompletableFuture<Void> printed = receipt.thenAcceptAsync(
                    System.out::println, executor);

            // Only the caller waits. allOf completes when both actions finish
            // and reports an exceptional result if a stage failed.
            CompletableFuture.allOf(audit, printed).get(5, TimeUnit.SECONDS);
        }
    }

    private static void log(String message) {
        System.out.printf("[%s] %s%n", Thread.currentThread().getName(), message);
    }
}
