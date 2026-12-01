package multithreading;

import java.util.List;

public final class CyclicBarrierChallenges {
    private CyclicBarrierChallenges() {
    }

    public static int cyclicBarrierSimple() throws Exception {
        // Simple challenge
        // Start one worker per reading. Record each reading in its own slot before awaiting the
        // barrier. Sum the slots in the barrier action and return 60.
        // Syntax: new CyclicBarrier(parties, barrierAction); barrier.await(timeout, unit)
        List<Integer> readings = List.of(10, 20, 30);

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> cyclicBarrierMedium() throws Exception {
        // Medium challenge
        // Reuse the same barrier for two phases. Each worker contributes one value per phase.
        // Capture each phase total in the barrier action and return [12, 9].
        // Syntax: new CyclicBarrier(parties, barrierAction); barrier.await(timeout, unit)
        List<List<Integer>> phases = List.of(List.of(2, 4, 6), List.of(1, 3, 5));

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean cyclicBarrierAdvanced() throws Exception {
        // Advanced challenge
        // Start only one participant so its bounded await times out. Verify the barrier becomes
        // broken, reset it after the participant has exited, then run both participants
        // successfully. Return whether both outcomes were observed.
        // Syntax: new CyclicBarrier(parties, barrierAction); barrier.await(timeout, unit)
        int parties = 2;
        long timeoutMillis = 100;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
