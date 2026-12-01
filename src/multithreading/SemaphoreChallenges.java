package multithreading;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;

public final class SemaphoreChallenges {
    private SemaphoreChallenges() {
    }

    public static int semaphoreSimple() throws Exception {
        // Simple challenge
        // Run six jobs through a two-permit semaphore. Return availablePermits after all jobs
        // finish. Expect 2. Release only permits that were acquired.
        // Syntax: new Semaphore(permits); semaphore.acquire(); semaphore.release(); semaphore.tryAcquire(timeout, unit)
        int permits = 2;
        int jobCount = 6;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static int semaphoreMedium() throws Exception {
        // Medium challenge
        // Model a service that accepts at most two concurrent calls. Track current and peak
        // active calls atomically inside the permit-protected section. Return the peak, which
        // must be between 1 and 2.
        // Syntax: new Semaphore(permits); semaphore.acquire(); semaphore.release(); semaphore.tryAcquire(timeout, unit)
        int permits = 2;
        int jobCount = 6;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean semaphoreAdvanced() throws Exception {
        // Advanced challenge
        // Hold the only permit in a worker until the caller's timed tryAcquire expires. Return
        // whether the caller timed out and the full permit count was restored after cleanup.
        // Syntax: new Semaphore(permits); semaphore.acquire(); semaphore.release(); semaphore.tryAcquire(timeout, unit)
        Semaphore slots = new Semaphore(1);
        CountDownLatch ownerReady = new CountDownLatch(1);
        CountDownLatch releaseOwner = new CountDownLatch(1);
        long timeoutMillis = 100;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
