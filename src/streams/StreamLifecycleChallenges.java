package streams;

import java.util.*;
import java.util.stream.Stream;

import static streams.StreamChallengeData.EXTRA_WORDS;
import static streams.StreamChallengeData.WORDS;

public final class StreamLifecycleChallenges {
    private StreamLifecycleChallenges() {
    }

    public static List<String> iteratorSimple() {
        // Option A: Classic explicit Iterator pull loop (most common interview expectation for iterator())
        List<String> words = WORDS;
        List<String> result = new ArrayList<>(words.size());

        Iterator<String> iterator = words.stream().iterator();
        while (iterator.hasNext()) {
            result.add(iterator.next());
        }
        return result;
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> iteratorMedium() {
        // Medium challenge
        // Read up to two distinct words via the iterator.
        // Syntax: stream.iterator()
        List<String> words = WORDS;
        Set<String> result = new HashSet<>(words.size());

        Iterator<String> iterator = words.stream().iterator();
        while (iterator.hasNext()) {
            result.add(iterator.next());
        }
        return result.stream().toList();

        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> iteratorAdvanced() {
        // Advanced challenge
        // Using iterators over separately sorted word streams, merge the sources in sorted order,
        // retaining duplicates.
        // Syntax: stream.iterator()
        List<String> words = WORDS;
        List<String> extraWords = EXTRA_WORDS;
        List<String> words = WORDS;
        List<String> extraWords = EXTRA_WORDS;

// 1. Obtain pull-based iterators over the two separately sorted streams
        Iterator<String> it1 = words.stream().sorted().iterator();
        Iterator<String> it2 = extraWords.stream().sorted().iterator();

        List<String> merged = new ArrayList<>(words.size() + extraWords.size());

// 2. Prime one lookahead element from each iterator (since Iterator has no peek())
        String next1 = it1.hasNext() ? it1.next() : null;
        String next2 = it2.hasNext() ? it2.next() : null;

// 3. Merge in sorted order while BOTH streams still have elements
        while (next1 != null && next2 != null) {
            if (next1.compareTo(next2) <= 0) { // <= keeps stability & retains duplicates
                merged.add(next1);
                next1 = it1.hasNext() ? it1.next() : null;
            } else {
                merged.add(next2);
                next2 = it2.hasNext() ? it2.next() : null;
            }
        }

// 4. Drain whichever iterator still has remaining sorted elements
        if (next1 != null) {
            merged.add(next1);
            it1.forEachRemaining(merged::add);
        }
        if (next2 != null) {
            merged.add(next2);
            it2.forEachRemaining(merged::add);
        }

        return merged;
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> spliteratorSimple() {
        // Simple challenge
        // Traverse the source with its stream spliterator.
        // Syntax: stream.spliterator(); spliterator.trySplit(); spliterator.tryAdvance(action)
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> spliteratorMedium() {
        // Medium challenge
        // Read at most two words using tryAdvance.
        // Syntax: stream.spliterator(); spliterator.trySplit(); spliterator.tryAdvance(action)
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> spliteratorAdvanced() {
        // Advanced challenge
        // Try splitting an ordered source once and drain the split before the remainder to
        // reconstruct encounter order.
        // Syntax: stream.spliterator(); spliterator.trySplit(); spliterator.tryAdvance(action)
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> onCloseSimple() {
        // Simple challenge
        // Close a stream and record one handler message.
        // Syntax: stream.onClose(handler); stream.close()
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> onCloseMedium() {
        // Medium challenge
        // Use try-with-resources and record a traversal message before the close message.
        // Syntax: stream.onClose(handler); stream.close()
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> onCloseAdvanced() {
        // Advanced challenge
        // Register two close handlers where the first throws and the second records a message. Catch
        // the expected exception and return a trace showing the execution order.
        // Syntax: stream.onClose(handler); stream.close()
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }
}
