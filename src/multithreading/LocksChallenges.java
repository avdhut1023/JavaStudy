package multithreading;

import java.util.concurrent.CountDownLatch;
import java.util.Map;

public final class LocksChallenges {
    private LocksChallenges() {
    }

    public static int locksSimple() throws Exception {
        // Simple challenge
        // Use the Lock interface to protect updates to a shared counter. Release the lock in
        // finally and return 1500 after joining the workers.
        // Syntax: Lock lock = new ReentrantLock(); lock.lock(); try { ... } finally { lock.unlock(); }; lock.tryLock(timeout, unit)
        int workers = 3;
        int updatesPerWorker = 500;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean locksMedium() throws Exception {
        // Medium challenge
        // Simulate a busy checkout lock. Keep it owned by a worker until the caller's timed
        // tryLock completes. Return whether the caller failed to acquire it and release the
        // owner in finally.
        // Syntax: Lock lock = new ReentrantLock(); lock.lock(); try { ... } finally { lock.unlock(); }; lock.tryLock(timeout, unit)
        CountDownLatch ownerReady = new CountDownLatch(1);
        CountDownLatch releaseOwner = new CountDownLatch(1);
        long timeoutMillis = 100;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Map<String, Integer> locksAdvanced() throws Exception {
        // Advanced challenge
        // Give each account its own Lock. Run opposite-direction transfers using a consistent
        // account-ID ordering for acquiring both locks. Release in reverse order and return
        // A=100, B=100.
        // Syntax: Lock lock = new ReentrantLock(); lock.lock(); try { ... } finally { lock.unlock(); }; lock.tryLock(timeout, unit)
        Map<String, Integer> initialBalances = Map.of("A", 100, "B", 100);
        int transfersPerWorker = 20;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
