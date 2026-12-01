package multithreading;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;

public final class ReentrantLockChallenges {
    private ReentrantLockChallenges() {
    }

    public static int reentrantLockSimple() throws Exception {
        // Simple challenge
        // Acquire the same lock in an outer and inner method. Return the inner hold count of 2.
        // Release each acquisition in its own finally block.
        // Syntax: new ReentrantLock(fair); lock.getHoldCount(); lock.lockInterruptibly(); lock.newCondition()
        ReentrantLock lock = new ReentrantLock();

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static String reentrantLockMedium() throws Exception {
        // Medium challenge
        // Pass the message from a producer to a consumer using a Condition. Guard the readiness
        // predicate with the lock, wait in a loop with a bounded timeout, and return the
        // message.
        // Syntax: new ReentrantLock(fair); lock.getHoldCount(); lock.lockInterruptibly(); lock.newCondition()
        ReentrantLock lock = new ReentrantLock(true);
        String message = "order-ready";

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean reentrantLockAdvanced() throws Exception {
        // Advanced challenge
        // Hold the lock in the caller and have a worker attempt lockInterruptibly. Interrupt the
        // worker once it signals it is about to attempt the acquisition. Return whether it
        // exited through InterruptedException.
        // Syntax: new ReentrantLock(fair); lock.getHoldCount(); lock.lockInterruptibly(); lock.newCondition()
        ReentrantLock lock = new ReentrantLock();
        CountDownLatch attempting = new CountDownLatch(1);

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
