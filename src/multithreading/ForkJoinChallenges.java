package multithreading;

import java.util.List;
import java.util.Map;

public final class ForkJoinChallenges {
    private ForkJoinChallenges() {
    }

    public static int forkJoinSimple() throws Exception {
        // Simple challenge
        // Write a RecursiveTask that sums a half-open array range. Sum directly at or below the
        // threshold, otherwise split and combine. Return 30.
        // Syntax: pool.invoke(task); task.fork(); task.join(); class Task extends RecursiveTask<R> { protected R compute() { ... } }
        int[] values = {2, 4, 6, 8, 10};
        int threshold = 2;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static int forkJoinMedium() throws Exception {
        // Medium challenge
        // Find the maximum with a RecursiveTask on the supplied nonempty array. Use a base case
        // for short ranges and merge subtask results. Expect -3.
        // Syntax: pool.invoke(task); task.fork(); task.join(); class Task extends RecursiveTask<R> { protected R compute() { ... } }
        int[] values = {-14, -7, -22, -3, -10};
        int threshold = 2;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Map<String, Integer> forkJoinAdvanced() throws Exception {
        // Advanced challenge
        // Count token frequencies with Fork/Join. Each leaf builds its own mutable map. Merge
        // results after joining and return java=3, lock=2, task=1.
        // Syntax: pool.invoke(task); task.fork(); task.join(); class Task extends RecursiveTask<R> { protected R compute() { ... } }
        List<String> tokens = List.of("java", "lock", "java", "task", "lock", "java");
        int threshold = 2;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
